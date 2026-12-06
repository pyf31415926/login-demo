package com.pyf.logindemo.service;

import com.pyf.logindemo.entity.SysUser;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author javaer
 * @since 2026-11-20
 */
public interface SysUserService extends IService<SysUser> {
    SysUser getSysUserByUserName(String username);
}
