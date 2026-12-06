package com.pyf.logindemo.service;

import com.pyf.logindemo.entity.dto.LoginDto;
import com.pyf.logindemo.entity.resp.DataResponse;

import javax.servlet.http.HttpServletRequest;

public interface LoginService {
    DataResponse<String> login(LoginDto loginDto);

}
