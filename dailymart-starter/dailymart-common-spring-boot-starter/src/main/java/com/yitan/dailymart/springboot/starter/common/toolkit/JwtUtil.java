/*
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

package com.yitan.dailymart.springboot.starter.common.toolkit;

import cn.hutool.crypto.SecureUtil;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import com.yitan.dailymart.springboot.starter.common.exception.BusinessException;
import com.yitan.dailymart.springboot.starter.common.exception.ErrorCode;

import java.text.ParseException;
import java.util.Date;

/**
 * @author jam
 * 公众号：JAVA日知录
 * JWT工具类
 * @date 2023/6/14 22:47
 */
public class JwtUtil {
    
    private static final String SECRET_KEY = "DailyMart-DDD";
    private static final long EXPIRATION_TIME = 6000_000; // 10 minutes in milliseconds
    
    public static String createJWT(String subject) throws JOSEException {
        String secret = SecureUtil.md5(SECRET_KEY);
        // 创建一个空的 JWT 构建器
        JWSSigner signer = new MACSigner(secret);
        JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
                .subject(subject)
                .expirationTime(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .build();
        
        SignedJWT signedJWT = new SignedJWT(new JWSHeader(JWSAlgorithm.HS256), claimsSet);
        
        // 签名 JWT
        signedJWT.sign(signer);
        
        // 返回 JWT 字符串
        return signedJWT.serialize();
    }
    
    public static String getSubjectFromJWT(String jwt) throws ParseException, JOSEException {
        SignedJWT signedJWT = SignedJWT.parse(jwt);
        
        JWSVerifier jwsVerifier = new MACVerifier(SecureUtil.md5(SECRET_KEY));
        
        if (!signedJWT.verify(jwsVerifier)) {
            throw new BusinessException(ErrorCode.JWT_PARSE_ERROR, "Token签名不合法");
        }
        
        // 验证过期时间
        Date expirationTime = signedJWT.getJWTClaimsSet().getExpirationTime();
        
        if (expirationTime == null || expirationTime.before(new Date())) {
            throw new BusinessException(ErrorCode.JWT_PARSE_ERROR, "Token已过期");
        }
        
        return signedJWT.getJWTClaimsSet().getSubject();
    }
    
    public static void main(String[] args) throws ParseException, JOSEException {
        // String jwt = "eyJhbGciOiJIUzI1NiJ9.eyJleHAiOjE3MTA0ODM3NDksInN1YiI6ImppYW56aDUifQ.3E5-pYCcgt4hnwEVHKpvilg7WK04IgOOzfQTl9OQpiE";
        
        // String subjectFromJWT = getSubjectFromJWT(jwt);
        //
        // System.out.println("登录主体:" + subjectFromJWT);
        
    }
    
}
