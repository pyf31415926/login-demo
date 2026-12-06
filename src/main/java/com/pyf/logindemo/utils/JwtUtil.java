package com.pyf.logindemo.utils;

import cn.hutool.json.JSONUtil;
import com.pyf.logindemo.entity.LoginUser;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.concurrent.TimeUnit;

@Component
public class JwtUtil {
    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expire}")
    private long expire;

    private final String loginKey= "login:token:";

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    private SecretKey getSignKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    // 生成 Token
    public String createToken(Long userId) {
        Date now = new Date();
        Date expireDate = new Date(now.getTime() + expire);
        return Jwts.builder()
                .setSubject(String.valueOf(userId))
                .setIssuedAt(now)
                .setExpiration(expireDate)
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // 解析用户名
    public Long parseToken(String token) {
        String sub = Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
        if(sub==null){
            throw new RuntimeException("无效的token");
        }
        return Long.valueOf(sub);
    }
    public LoginUser getLoginUser(String token){
        String value = stringRedisTemplate.opsForValue().get(loginKey + token);
        if(StringUtils.isBlank(value)){
            return null;
        }
        //刷新令牌有效期

        LoginUser loginUser = JSONUtil.toBean(value,LoginUser.class);
        return loginUser;
    }

    //刷新令牌有效期
    public void refreshToken(String token,LoginUser loginUser){
        stringRedisTemplate.opsForValue().set(loginKey + token,JSONUtil.toJsonStr(loginUser),2, TimeUnit.HOURS);
    }
    // 校验 Token
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(getSignKey()).build().parseClaimsJws(token);
            return true;
        } catch (ExpiredJwtException e) {
            System.out.println("Token 已过期");
        } catch (JwtException | IllegalArgumentException e) {
            System.out.println("Token 无效");
        }
        return false;
    }
}
