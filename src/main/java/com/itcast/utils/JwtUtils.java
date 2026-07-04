package com.itcast.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

public class JwtUtils {
    //密钥 （重要：不能泄露，长度至少256位）
    private static final String SECRET = "itheima_zhineng_study_2023_secret_key_for_jwt!@#";
    private static final SecretKey KEY = Keys.hmacShaKeyFor(SECRET.getBytes());
    //过期时间 12小时
    private static final long EXPIRE_TIME = 12 * 60 * 60 * 1000;

    //生成JWT令牌
    public static String generateToken(Map<String, Object> claims) {
        return Jwts.builder()
                .claims(claims)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRE_TIME))
                .signWith(KEY)
                .compact();
    }

    //解析JWT令牌
    public static Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
