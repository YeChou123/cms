package cn.edu.guet.cms3.service;


import cn.edu.guet.cms3.dto.PermissionDTO;
import cn.edu.guet.cms3.entity.Permission;
import cn.edu.guet.cms3.util.PageRequest;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.data.domain.Page;

import java.util.List;

public interface PermissionService {
    IPage<Permission> getPermissions(Page<Permission> page);

    //getPermissionTree:查询权限树，给父级下拉框使用
    List<Permission> getPermissionTree();

    //新增权限
    Permission createPermission(PermissionDTO permissionDTO);

    //编辑权限
    Permission updatePermission(Integer id, PermissionDTO permissionDTO);

    //删除权限
    void deletePermission(Integer id);

    IPage<Permission> getPermissionPage(PageRequest pageRequest);
}
