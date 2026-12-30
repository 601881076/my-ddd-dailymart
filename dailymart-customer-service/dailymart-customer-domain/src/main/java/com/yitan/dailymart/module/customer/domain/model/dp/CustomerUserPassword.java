/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.domain.model.dp;

import com.yitan.dailymart.springboot.starter.common.toolkit.BcryptUtil;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * Description 密码的值对象
 *
 * <p>该对象用于封装用户密码在领域模型中的表示。为了避免调用方直接传入密码字符串，
 * 该类通过私有构造方法 + 静态工厂方法控制创建过程。</p>
 * <p>密码有两种来源：</p>
 * <ul>
 *     <li>明文密码：通常来自用户注册、修改密码等场景，需要先加密再保存。</li>
 *     <li>密文密码：通常来自数据库查询结果，已经加密过，不能重复加密。</li>
 * </ul>
 * <p>因此本类提供两个静态工厂方法：</p>
 * <ul>
 *     <li>{@link #fromPlainText(String)}：接收明文密码，内部完成加密。</li>
 *     <li>{@link #fromHashed(String)}：接收已加密密码，直接包装为密码值对象。</li>
 * </ul>
 * <p>这样可以让调用方明确表达密码来源，避免误把明文密码直接保存，
 * 或者把数据库中的密文密码再次加密。</p>
 * <p>使用示例：</p>
 * <pre>
 * // 用户注册：传入明文密码，内部会加密
 * CustomerUserPassword password =
 *         CustomerUserPassword.fromPlainText(registerDTO.getPassword());
 * // 数据库还原：传入已加密密码，不再重复加密
 * CustomerUserPassword password =
 *         CustomerUserPassword.fromHashed(customerUserDO.getPassword());
 * // 登录校验：用明文密码和当前密文密码进行匹配
 * boolean matched = password.matches(loginDTO.getPassword());
 * </pre>
 * Author
 * Date 2026/6/15
 * Version 1.0
 **/
@Data
public class CustomerUserPassword implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private final String password;

    public CustomerUserPassword(String password) {
        this.password = password;
    }

    /**
     * 使用静态工厂方式构建密码对象
     *
     * @param plainTextPassword 明文密码
     * @return 密码值对象
     */
    public static CustomerUserPassword fromPlainText(String plainTextPassword) {
        return new CustomerUserPassword(encrypt(plainTextPassword));
    }

    /**
     * 使用静态工厂方式构建密码对象
     *
     * @param hashedPassword 密文密码
     * @return 密码值对象
     */
    public static CustomerUserPassword fromHashed(String hashedPassword) {
        return new CustomerUserPassword(hashedPassword);
    }

    /**
     * 密码加密
     *
     * @param plainTextPassword 明文密码
     * @return 密文密码
     */
    private static String encrypt(String plainTextPassword) {
        return BcryptUtil.hashPassword(plainTextPassword);
    }

    /**
     * 密码匹配是否正确
     *
     * @param plainTextPassword 明文密码
     * @return 密码是否正确: true-正确; false-错误
     */
    public boolean matches(String plainTextPassword) {
        return BcryptUtil.checkPassword(plainTextPassword, this.password);
    }
}
