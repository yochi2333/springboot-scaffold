package com.quickboot.system.convert;

import com.quickboot.system.dto.SysRoleCreateDTO;
import com.quickboot.system.dto.SysRoleUpdateDTO;
import com.quickboot.system.entity.SysRole;
import com.quickboot.system.vo.SysRoleVO;
import org.mapstruct.*;

import java.util.List;

/**
 * 角色对象转换器
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysRoleConvert {

    SysRoleVO toVO(SysRole entity);

    List<SysRoleVO> toVOList(List<SysRole> entities);

    SysRole toEntity(SysRoleCreateDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(SysRoleUpdateDTO dto, @MappingTarget SysRole entity);
}
