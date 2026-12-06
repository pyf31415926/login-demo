package com.pyf.logindemo.controller;

import com.pyf.logindemo.entity.LoginUser;
import com.pyf.logindemo.entity.dto.LoginDto;
import com.pyf.logindemo.entity.resp.DataResponse;
import com.pyf.logindemo.service.LoginService;
import com.pyf.logindemo.utils.JwtUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

@RestController
public class LoginController {

    @Resource
    private LoginService loginService;

    @Resource
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public DataResponse<String> login(@RequestBody LoginDto loginDto){
        return loginService.login(loginDto);
    }

}
