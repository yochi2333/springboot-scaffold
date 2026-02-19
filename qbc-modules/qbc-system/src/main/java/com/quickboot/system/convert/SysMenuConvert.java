package com.quickboot.system.convert;

import com.quickboot.system.dto.SysMenuCreateDTO;
import com.quickboot.system.dto.SysMenuUpdateDTO;
import com.quickboot.system.entity.SysMenu;
import com.quickboot.system.vo.MenuTreeVO;
import com.quickboot.system.vo.SysMenuVO;
import org.mapstruct.*;

import java.util.List;

/**
 * 菜单对象转换器
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysMenuConvert {

    SysMenuVO toVO(SysMenu entity);

    List<SysMenuVO> toVOList(List<SysMenu> entities);

    MenuTreeVO toTreeVO(SysMenu entity);

    List<MenuTreeVO> toTreeVOList(List<SysMenu> entities);

    SysMenu toEntity(SysMenuCreateDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(SysMenuUpdateDTO dto, @MappingTarget SysMenu entity);
}
