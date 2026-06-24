package cn.edu.guet.cms3.dto;

import cn.edu.guet.cms3.entity.MenuType;
import lombok.Data;

//新增和编辑权限使用该DTO
@Data
public class PermissionDTO {
    private String name;
    private MenuType menuType;
    private String code;
    private String path;
    private Integer parentiId;
    private Integer sort;

    public Integer getParentId() {
        return null;
    }
}
