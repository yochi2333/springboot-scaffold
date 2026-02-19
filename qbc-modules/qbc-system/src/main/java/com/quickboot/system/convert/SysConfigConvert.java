package com.quickboot.system.convert;

import com.quickboot.system.dto.SysConfigCreateDTO;
import com.quickboot.system.dto.SysConfigUpdateDTO;
import com.quickboot.system.entity.SysConfig;
import com.quickboot.system.vo.SysConfigVO;
import org.mapstruct.*;

import java.util.List;

/**
 * 参数配置对象转换器
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysConfigConvert {

    SysConfigVO toVO(SysConfig entity);

    List<SysConfigVO> toVOList(List<SysConfig> entities);

    SysConfig toEntity(SysConfigCreateDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(SysConfigUpdateDTO dto, @MappingTarget SysConfig entity);
}
