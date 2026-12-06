package com.pyf.logindemo.service.impl;

import com.pyf.logindemo.entity.SysUser;
import com.pyf.logindemo.mapper.SysUserMapper;
import com.pyf.logindemo.service.SysUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author javaer
 * @since 2026-11-20
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {
    @Resource
    private SysUserMapper sysUserMapper;
    @Override
    public SysUser getSysUserByUserName(String username) {
        return sysUserMapper.selectSysUserByUserName(username);
    }
}
