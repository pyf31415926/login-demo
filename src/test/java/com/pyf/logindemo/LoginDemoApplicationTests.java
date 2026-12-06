package com.pyf.logindemo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.annotation.Resource;

@SpringBootTest
class LoginDemoApplicationTests {

    @Resource
    private PasswordEncoder passwordEncoder;

    @Test
    void getPassword() {
        System.out.println(passwordEncoder.encode("pyf123"));
    }

}
