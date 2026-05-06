package cn.edu.guet.cms3.service.impl;

import cn.edu.guet.cms3.dto.LoginDTO;
import cn.edu.guet.cms3.mapper.LoginMapper;
import cn.edu.guet.cms3.service.LoginService;
import cn.edu.guet.cms3.vo.UserLoginVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("test")
public class LoginServiceImpl implements LoginService {

    @Autowired
    private LoginMapper loginMapper;

    @Override
    public UserLoginVO login(LoginDTO loginDTO) {
        return loginMapper.login(loginDTO);
    }
}
