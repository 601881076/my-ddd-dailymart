/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.infrastructure.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.yitan.dailymart.module.customer.domain.model.aggregate.CustomerUser;
import com.yitan.dailymart.module.customer.domain.model.valueobject.UserId;
import com.yitan.dailymart.module.customer.domain.repository.CustomerUserRepository;
import com.yitan.dailymart.module.customer.infrastructure.converter.CustomerUserConverter;
import com.yitan.dailymart.module.customer.infrastructure.dao.entity.CustomerUserDO;
import com.yitan.dailymart.module.customer.infrastructure.dao.mapper.CustomerUserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * Description
 * 仓储实现层, 位于基础设施层
 * Author
 * Date 2026/6/17
 * Version 1.0
 **/
@Repository
@RequiredArgsConstructor(onConstructor_ = {@Autowired})
@Slf4j
public class CustomerUserRepositoryImpl implements CustomerUserRepository {
    private final CustomerUserConverter customerUserConverter;
    private final CustomerUserMapper customerMapper;
    /**
     * 保存一个Aggregate
     * 保存后自动重置追踪条件
     */
    @Override
    public CustomerUser save(CustomerUser aggregate) {
        if (aggregate.getId() != null && aggregate.getId().getValue() > 0) {
            // update
            CustomerUserDO customerUserDO = customerUserConverter.domainToDO(aggregate);
            customerMapper.updateById(customerUserDO);
            return aggregate;
        }

        // insert
        CustomerUserDO customerUserDO = customerUserConverter.domainToDO(aggregate);

        int insert = customerMapper.insert(customerUserDO);
        if (insert < 1) {
            throw new RuntimeException("用户插入异常");
        }

        aggregate.setId(new UserId(customerUserDO.getCustomerId()));
        return aggregate;
    }

    /**
     * 根据条件查询记录条数。
     *
     * @param email    用户邮箱
     * @param userName 用户名称
     * @param phone    用户手机号
     * @return 用户信息
     */
    @Override
    public Long countByUserNameOrEmailOrTelephone(String userName, String email, String phone) {
        QueryWrapper<CustomerUserDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.or().eq("user_name", userName).or().eq("email", email).or().eq("phone", phone);

        return customerMapper.selectCount(queryWrapper);
    }

    @Override
    public CustomerUser findBasicInfoByPhone(String phone) {
        return null;
    }

    /**
     * 根据用户名称查找用户信息
     *
     * @param username 用户名称
     * @return 用户信息
     */
    @Override
    public CustomerUser findBasicInfoByUserName(String username) {
        LambdaQueryWrapper<CustomerUserDO> queryWrapper = Wrappers.lambdaQuery(CustomerUserDO.class).eq(CustomerUserDO::getUserName, username);
        CustomerUserDO customerUserDO = customerMapper.selectOne(queryWrapper);
        return customerUserConverter.fromData(customerUserDO);
    }

    @Override
    public CustomerUser findBasicInfoByEmail(String email) {
        return null;
    }

    /**
     * 根据 用户ID 查找用户聚合对象
     * @param userId
     * @return
     */
    @Override
    public CustomerUser find(UserId userId) {
        CustomerUserDO customerUserDO = customerMapper.selectById(userId.getValue());
        return customerUserConverter.fromData(customerUserDO);
    }

    @Override
    public void remove(CustomerUser aggregate) {
        return;
    }

}
