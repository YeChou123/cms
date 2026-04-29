package cn.edu.guet.cms3.service.impl;

import cn.edu.guet.cms3.entity.Role;
import cn.edu.guet.cms3.mapper.RoleMapper;
import cn.edu.guet.cms3.service.RoleService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleMapper roleMapper;

    @Override
    public List<Role> getRoleInfoPage() {

//        roleMapper.selectPage();
        return roleMapper.getRoleInfoPage();
    }
}
