package cn.edu.guet.cms3.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LoginVO {
        private int id;
        private String username;
        private LocalDateTime createTime;
        private LocalDateTime updateTime;
}
