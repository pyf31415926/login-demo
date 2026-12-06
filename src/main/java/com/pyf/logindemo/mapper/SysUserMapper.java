package com.pyf.logindemo.mapper;

import com.pyf.logindemo.entity.SysUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author javaer
 * @since 2026-11-20
 */
public interface SysUserMapper extends BaseMapper<SysUser> {
    SysUser selectSysUserByUserName(String username);
}
