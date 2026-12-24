/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.common.toolkit;

import cn.hutool.crypto.digest.BCrypt;

/**
 * Description 密码加密工具类
 * Author
 * Date 2026/6/15
 * Version 1.0
 **/
public class BcryptUtil {

    /**
     * 密码加密
     *
     * @param plainTextPassword 明文密码
     * @return 加密密钥
     */
    public static String hashPassword(String plainTextPassword) {
        return BCrypt.hashpw(plainTextPassword, BCrypt.gensalt());
    }

    /**
     * 验证密码是否正确
     *
     * @param plainTextPassword 明文密码
     * @param hashPassword      加密密文
     * @return 密码是否正确: true-正确; false-错误
     */
    public static boolean checkPassword(String plainTextPassword, String hashPassword) {
        return BCrypt.checkpw(plainTextPassword, hashPassword);
    }
}
