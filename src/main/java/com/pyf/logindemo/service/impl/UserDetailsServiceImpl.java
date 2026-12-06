package com.pyf.logindemo.service.impl;

import com.pyf.logindemo.entity.LoginUser;
import com.pyf.logindemo.entity.SysRole;
import com.pyf.logindemo.entity.SysUser;
import com.pyf.logindemo.service.SysRoleService;
import com.pyf.logindemo.service.SysUserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Resource
    private SysUserService sysUserService;
    @Resource
    private SysRoleService roleService;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser user = sysUserService.getSysUserByUserName(username);
        if(user==null){
            throw new UsernameNotFoundException("用户不存在！");
        }
        LoginUser loginUser = new LoginUser();
        loginUser.setUser(user);
        loginUser.setUserId(user.getUserId());
        loginUser.setPermissions(roleService.getRoles(user.getUserId()));
        return loginUser;
    }
}
