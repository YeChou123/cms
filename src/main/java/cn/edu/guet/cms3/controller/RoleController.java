package cn.edu.guet.cms3.controller;

import cn.edu.guet.cms3.annotation.RequiresPermission;
import cn.edu.guet.cms3.entity.Role;
import cn.edu.guet.cms3.service.RoleService;
import cn.edu.guet.cms3.util.PageRequest;
import cn.edu.guet.cms3.util.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @PostMapping("/getRoleInfoPage")
    public Result<IPage<Role>> getRoleInfoPage(@RequestBody PageRequest pageRequest) {
        log.info("前端的分页参数：{}，{}",pageRequest.getCurrentPage(),pageRequest.getPageSize());

        return Result.success(roleService.getRoleInfoPage(pageRequest));
    }
    @RequiresPermission("role:delete")
    @DeleteMapping("/{id}")
    public Result deleteRole(@PathVariable Integer id) {
        log.info("这是删除角色控制器这是删除角色控制器这是删除角色控制器这是删除角色控制器这是删除角色控制器");
        return roleService.deleteRole(id);
    }
}
