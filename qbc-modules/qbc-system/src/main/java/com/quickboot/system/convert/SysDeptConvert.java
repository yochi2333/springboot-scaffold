package com.quickboot.system.convert;

import com.quickboot.system.dto.SysDeptCreateDTO;
import com.quickboot.system.dto.SysDeptUpdateDTO;
import com.quickboot.system.entity.SysDept;
import com.quickboot.system.vo.SysDeptVO;
import org.mapstruct.*;

import java.util.List;

/**
 * 部门对象转换器
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysDeptConvert {

    SysDeptVO toVO(SysDept entity);

    List<SysDeptVO> toVOList(List<SysDept> entities);

    SysDept toEntity(SysDeptCreateDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(SysDeptUpdateDTO dto, @MappingTarget SysDept entity);
}
