package com.quickboot.system.convert;

import com.quickboot.system.dto.SysDictTypeCreateDTO;
import com.quickboot.system.dto.SysDictTypeUpdateDTO;
import com.quickboot.system.entity.SysDictType;
import com.quickboot.system.vo.SysDictTypeVO;
import org.mapstruct.*;

import java.util.List;

/**
 * 字典类型对象转换器
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysDictTypeConvert {

    SysDictTypeVO toVO(SysDictType entity);

    List<SysDictTypeVO> toVOList(List<SysDictType> entities);

    SysDictType toEntity(SysDictTypeCreateDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(SysDictTypeUpdateDTO dto, @MappingTarget SysDictType entity);
}
