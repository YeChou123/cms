package cn.edu.guet.cms3.controller;

import cn.edu.guet.cms3.entity.Role;
import cn.edu.guet.cms3.service.RoleService;
import cn.edu.guet.cms3.util.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping("/getRoleInfoPage")
    public Result<IPage<Role>> getRoleInfoPage(int current, int size) {
        return Result.success(roleService.getRoleInfoPage(current, size));
    }
}
