/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.ddd.repository;

import com.yitan.dailymart.springboot.starter.ddd.marker.Aggregate;
import com.yitan.dailymart.springboot.starter.ddd.marker.Identifier;

/**
 * Description
 * 仓储层的公共接口
 *
 * Author tanyi
 * Date 2026/6/15
 * Version 1.0
 **/
public interface Repository<T extends Aggregate<ID>, ID extends Identifier<?>> {

    /**
     * 删除聚合。
     *
     * @param aggregate 待删除的聚合根
     */
    void remove(T aggregate);

    /**
     * 通过标识查询聚合。
     *
     * @param id 聚合标识
     * @return 聚合根，未找到时返回 null
     */
    T find(ID id);

    /**
     * 保存聚合。
     *
     * @param aggregate 待保存的聚合根
     * @return 保存后的聚合根
     */
    T save(T aggregate);
}
