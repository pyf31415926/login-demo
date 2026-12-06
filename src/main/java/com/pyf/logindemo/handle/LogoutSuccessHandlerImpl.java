package com.pyf.logindemo.handle;

import com.alibaba.fastjson2.JSON;

import com.pyf.logindemo.entity.resp.DataResponse;
import com.pyf.logindemo.utils.ServletUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 自定义退出处理类 返回成功
 *
 */
@Configuration
public class LogoutSuccessHandlerImpl implements LogoutSuccessHandler
{
    private final String loginKey= "login:token:";

    @Resource
    StringRedisTemplate stringRedisTemplate;
    /**
     * 退出处理
     * 
     * @return
     */
    @Override
    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
            throws IOException, ServletException
    {
        String token = request.getHeader("Authorization");
        if (StringUtils.isNotBlank(token) && token.startsWith("Bearer ")) {
            token = token.replaceFirst("Bearer ","");
        }
        ServletUtils.renderString(response, JSON.toJSONString(DataResponse.of("注销成功!")));
    }
}
