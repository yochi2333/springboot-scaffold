package com.quickboot.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.system.dto.SysDictTypeCreateDTO;
import com.quickboot.system.dto.SysDictTypeQueryDTO;
import com.quickboot.system.dto.SysDictTypeUpdateDTO;
import com.quickboot.system.entity.SysDictType;
import com.quickboot.system.vo.SysDictTypeVO;

/**
 * 字典类型服务接口
 */
public interface SysDictTypeService extends IService<SysDictType> {

    Long createDictType(SysDictTypeCreateDTO dto);

    void updateDictType(SysDictTypeUpdateDTO dto);

    void deleteDictType(Long id);

    SysDictTypeVO getDictTypeById(Long id);

    PageResult<SysDictTypeVO> pageDictTypes(SysDictTypeQueryDTO dto);
}
