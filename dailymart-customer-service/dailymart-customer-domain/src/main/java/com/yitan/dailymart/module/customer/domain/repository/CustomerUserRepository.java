/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.domain.repository;

import com.yitan.dailymart.module.customer.domain.model.aggregate.CustomerUser;
import com.yitan.dailymart.module.customer.domain.model.valueobject.UserId;
import com.yitan.dailymart.springboot.starter.ddd.repository.Repository;

/**
 * Description
 * 我们应该把 Repository 当成一个中性的类似 Collection 的接口, 使用语法如 find、save、remove
 * Author tanyi
 * Date 2026/6/15
 * Version 1.0
 **/
public interface CustomerUserRepository extends Repository<CustomerUser, UserId> {

    /**
     * 根据手机号查找用户信息
     *
     * @param phone 手机号
     * @return 用户信息
     */
    CustomerUser findBasicInfoByPhone(String phone);

    /**
     * 根据用户名称查找用户信息
     *
     * @param username 用户名称
     * @return 用户信息
     */
    CustomerUser findBasicInfoByUserName(String username);

    /**
     * 根据用户邮箱查找用户信息
     *
     * @param email 用户邮箱
     * @return 用户信息
     */
    CustomerUser findBasicInfoByEmail(String email);

    /**
     * 根据条件查询记录条数。
     *
     * @param email    用户邮箱
     * @param userName 用户名称
     * @param phone    用户手机号
     * @return 用户信息
     */
    Long countByUserNameOrEmailOrTelephone(String userName, String email, String phone);
}
