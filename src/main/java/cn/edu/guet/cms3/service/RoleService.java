package cn.edu.guet.cms3.service;

import cn.edu.guet.cms3.entity.Role;
import cn.edu.guet.cms3.util.PageRequest;
import com.baomidou.mybatisplus.core.metadata.IPage;

import java.util.List;

public interface RoleService {
    IPage<Role> getRoleInfoPage(PageRequest pageRequest);
}
