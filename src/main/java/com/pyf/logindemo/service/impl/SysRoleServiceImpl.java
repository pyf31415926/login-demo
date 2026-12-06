package com.pyf.logindemo.service.impl;

import com.pyf.logindemo.entity.SysRole;
import com.pyf.logindemo.mapper.SysRoleMapper;
import com.pyf.logindemo.service.SysRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author javaer
 * @since 2026-11-20
 */
@Service
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements SysRoleService {
    @Resource
    private SysRoleMapper sysRoleMapper;
    @Override
    public List<String> getRoles(Long userId) {
        return sysRoleMapper.getRolesByUserId(userId);
    }
}
