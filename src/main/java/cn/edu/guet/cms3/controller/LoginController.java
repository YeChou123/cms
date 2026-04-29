package cn.edu.guet.cms3.controller;

import cn.edu.guet.cms3.dto.LoginDTO;
import cn.edu.guet.cms3.service.LoginService;
import cn.edu.guet.cms3.util.Result;
import cn.edu.guet.cms3.vo.LoginVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@Slf4j
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping("/login")
    public Result<Object> login(@RequestBody LoginDTO loginDTO) {
        log.info("用户名：{}，密码： {}", loginDTO.getUsername(), loginDTO.getPassword());
        LoginVO loginVO = loginService.login(loginDTO);
        if (loginVO != null) {
            return Result.success("登录成功");
        }
        return Result.fail(401, "登录失败");
    }
}
