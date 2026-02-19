package com.quickboot.system.convert;

import com.quickboot.system.dto.SysNoticeCreateDTO;
import com.quickboot.system.dto.SysNoticeUpdateDTO;
import com.quickboot.system.entity.SysNotice;
import com.quickboot.system.vo.SysNoticeVO;
import org.mapstruct.*;

import java.util.List;

/**
 * 通知公告对象转换器
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface SysNoticeConvert {

    SysNoticeVO toVO(SysNotice entity);

    List<SysNoticeVO> toVOList(List<SysNotice> entities);

    SysNotice toEntity(SysNoticeCreateDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(SysNoticeUpdateDTO dto, @MappingTarget SysNotice entity);
}
