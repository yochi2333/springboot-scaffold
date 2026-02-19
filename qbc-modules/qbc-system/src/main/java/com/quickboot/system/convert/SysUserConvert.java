package com.quickboot.system.convert;

import com.quickboot.system.dto.SysUserCreateDTO;
import com.quickboot.system.dto.SysUserUpdateDTO;
import com.quickboot.system.entity.SysUser;
import com.quickboot.system.vo.SysUserVO;
import org.mapstruct.*;

import java.util.List;

/**
 * 用户对象转换器
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysUserConvert {

    SysUserVO toVO(SysUser entity);

    List<SysUserVO> toVOList(List<SysUser> entities);

    SysUser toEntity(SysUserCreateDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(SysUserUpdateDTO dto, @MappingTarget SysUser entity);
}
