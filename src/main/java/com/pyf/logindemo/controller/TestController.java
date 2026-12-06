package com.pyf.logindemo.controller;

import com.pyf.logindemo.entity.resp.DataResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {
    @GetMapping("/getTest")
    @PreAuthorize("hasRole('admin')")
    public DataResponse<String> test(){
        return DataResponse.of("hello world!");
    }
}
