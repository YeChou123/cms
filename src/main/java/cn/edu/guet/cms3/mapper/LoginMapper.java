package cn.edu.guet.cms3.mapper;

import cn.edu.guet.cms3.dto.LoginDTO;
import cn.edu.guet.cms3.vo.LoginVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LoginMapper {
    LoginVO login(LoginDTO loginDTO);
}
