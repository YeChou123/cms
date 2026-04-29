package cn.edu.guet.cms3.service;


import cn.edu.guet.cms3.dto.LoginDTO;
import cn.edu.guet.cms3.vo.LoginVO;

public interface LoginService {
    LoginVO login(LoginDTO loginDTO);
}
