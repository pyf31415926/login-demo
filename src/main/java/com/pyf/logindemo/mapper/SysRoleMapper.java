package com.pyf.logindemo.mapper;

import com.pyf.logindemo.entity.SysRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author javaer
 * @since 2026-11-20
 */
public interface SysRoleMapper extends BaseMapper<SysRole> {
    List<String> getRolesByUserId(Long userId);
}
