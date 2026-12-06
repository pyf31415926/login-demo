package com.pyf.logindemo.config;

import com.pyf.logindemo.filter.JwtAuthenticationFilter;
import com.pyf.logindemo.handle.AuthenticationEntryPointImpl;
import com.pyf.logindemo.handle.CustomAccessDeniedHandler;
import com.pyf.logindemo.handle.LogoutSuccessHandlerImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.annotation.Resource;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
    @Resource
    private  JwtAuthenticationFilter jwtAuthFilter;

    private final String loginKey= "login:token:";

    @Resource
    StringRedisTemplate stringRedisTemplate;

    @Resource
    private AuthenticationEntryPointImpl authenticationEntryPointImpl;

    @Resource
    private CustomAccessDeniedHandler customAccessDeniedHandler;

    @Resource
    private LogoutSuccessHandlerImpl logoutSuccessHandler;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                .authorizeRequests()                          // 注意：用 authorizeRequests
                .antMatchers("/login").permitAll()
                .antMatchers("/doc.html", "/swagger-ui.html", "/swagger-resources/**", "/webjars/**",
                        "/v2/api-docs", "/v3/api-docs/**", "/druid/**", "/error").permitAll()
                .anyRequest().authenticated()
                .and()
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .exceptionHandling()
                //配置认证失败处理器
                .authenticationEntryPoint( authenticationEntryPointImpl)
                .accessDeniedHandler(customAccessDeniedHandler)
                .and()
//                .logout()
//                .addLogoutHandler((req, res, auth) -> {
//                    String token = req.getHeader("Authorization");
//                    if (StringUtils.isNotBlank(token) && token.startsWith("Bearer ")) {
//                        token = token.replaceFirst("Bearer ","");
//                    }
//                   stringRedisTemplate.delete(loginKey + token);
//                });// 添加Logout filter
            .logout().logoutSuccessHandler(logoutSuccessHandler);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService,
                                                       PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return new ProviderManager(provider);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}