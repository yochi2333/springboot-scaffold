package com.quickboot.system.convert;

import com.quickboot.system.dto.SysDictDataCreateDTO;
import com.quickboot.system.dto.SysDictDataUpdateDTO;
import com.quickboot.system.entity.SysDictData;
import com.quickboot.system.vo.SysDictDataVO;
import org.mapstruct.*;

import java.util.List;

/**
 * 字典数据对象转换器
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysDictDataConvert {

    SysDictDataVO toVO(SysDictData entity);

    List<SysDictDataVO> toVOList(List<SysDictData> entities);

    SysDictData toEntity(SysDictDataCreateDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(SysDictDataUpdateDTO dto, @MappingTarget SysDictData entity);
}
