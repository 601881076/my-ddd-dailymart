/*
 * DailyMart
 * DailyMart is a microservice-based e-commerce project implemented
 * with Domain-Driven Design (DDD).
 * Copyright (C) 2023 Java日知录
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.yitan.dailymart.springboot.starter.datasource.intecept;

import com.yitan.dailymart.springboot.starter.datasource.configuration.SlowSQLProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.executor.statement.StatementHandler;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.plugin.*;
import org.apache.ibatis.session.ResultHandler;

import java.sql.Statement;

/**
 * Description:
 * 实现数据库慢查询拦截器,可以根据实际情况发送到单独的日志或者消息中
 * @author Jam
 * @date 2023/8/15 15:21
 */
@Slf4j
@Intercepts({@Signature(type = StatementHandler.class, method = "query", args = {Statement.class, ResultHandler.class}),
        @Signature(type = StatementHandler.class, method = "update", args = {Statement.class}), @Signature(type = StatementHandler.class, method = "batch", args = {Statement.class})})
@RequiredArgsConstructor
public class SlowSqlInterceptor implements Interceptor {

    private final SlowSQLProperties slowSQLProperties;

    /**
     * 统计 MyBatis 查询、更新和批处理调用的耗时，达到阈值时记录慢 SQL。
     * 批处理场景统计的是语句加入批次的耗时。
     */
    @Override
    public Object intercept(Invocation invocation) throws Throwable {

        Object target = invocation.getTarget();
        long startTime = System.currentTimeMillis();

        StatementHandler statementHandler = (StatementHandler) target;
        try {
            return invocation.proceed();
        } finally {
            // 原调用正常返回或抛出异常时，都统计本次调用的耗时。
            long costTime = System.currentTimeMillis() - startTime;

            // 耗时达到配置的毫秒阈值后，再读取用于日志的 SQL。
            if (costTime >= slowSQLProperties.getCost()) {
                BoundSql boundSql = statementHandler.getBoundSql();

                String sql = boundSql.getSql();

                // 将连续的换行符替换为空格，便于在一行日志中查看 SQL。
                sql = sql.replaceAll("\\n+", " ");

                log.warn("WARN !!!,监测到慢查询SQL:[{}] 执行耗时 {} ms ", sql, costTime);
            }

        }
    }

    @Override
    public Object plugin(Object target) {
        return Plugin.wrap(target, this);
    }
}
