package com.quickboot.system.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 菜单树节点（精简版，用于角色分配菜单时的树选择）
 */
@Data
@Schema(description = "菜单树节点")
public class MenuTreeVO {

    @Schema(description = "菜单ID")
    private Long id;

    @Schema(description = "父菜单ID")
    private Long parentId;

    @Schema(description = "菜单名称")
    private String menuName;

    @Schema(description = "子菜单")
    private List<MenuTreeVO> children;
}
