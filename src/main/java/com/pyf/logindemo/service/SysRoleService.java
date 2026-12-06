package com.pyf.logindemo.service;

import com.pyf.logindemo.entity.SysRole;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author javaer
 * @since 2026-11-20
 */
public interface SysRoleService extends IService<SysRole> {
 List<String> getRoles(Long userId);
}
