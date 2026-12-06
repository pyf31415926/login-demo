package com.pyf.logindemo.service.impl;

import cn.hutool.json.JSONUtil;
import com.pyf.logindemo.entity.LoginUser;
import com.pyf.logindemo.entity.dto.LoginDto;
import com.pyf.logindemo.entity.resp.DataResponse;
import com.pyf.logindemo.service.LoginService;
import com.pyf.logindemo.utils.JwtUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Service
public class LoginServiceImpl implements LoginService {
    /**
     * 1.检查参数是否合法。
     * 2.根据用户名密码去user表查询是否存在。
     * 3.如果不存在，登录失败。
     * 4.如果存在，使用jwt，生成token返回给前端。
     * 5.token存入redis当中redis token:user信息 设置过期时间
     * （登录认证的时候，先认证token字符串是否合法，再去redis认证是否存在）。
     * @param loginDto
     * @return
     */
    @Resource
    private AuthenticationManager authenticationManager;

    @Resource
    private JwtUtil jwtUtil;

    @Resource
    private StringRedisTemplate stringRedisTemplate;

    private final String loginKey= "login:token:";

    @Override
    public DataResponse<String> login(LoginDto loginDto) {

        // 1. 触发 Spring Security 的认证流程（内部会调用 UserDetailsService 和 PasswordEncoder）
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDto.getUsername(),
                        loginDto.getPassword()
                )
        );
        if(Objects.isNull(authentication)){
            throw new RuntimeException("登录失败");
        }
        // 2. 认证成功，获取 UserDetails
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        LoginUser loginUser = (LoginUser)userDetails;
        String token = jwtUtil.createToken(loginUser.getUserId());
        stringRedisTemplate.opsForValue().set(loginKey+token, JSONUtil.toJsonStr(loginUser),2, TimeUnit.HOURS);
        return DataResponse.of(token);
    }
}
