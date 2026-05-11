package cn.edu.guet.cms3.service;

import cn.edu.guet.cms3.entity.Role;
import cn.edu.guet.cms3.util.PageRequest;
import cn.edu.guet.cms3.util.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;

import java.util.List;

public interface RoleService {
    IPage<Role> getRoleInfoPage(PageRequest pageRequest);

    Result deleteRole(Integer id);
}
