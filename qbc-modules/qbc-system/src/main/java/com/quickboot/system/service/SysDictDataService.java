package com.quickboot.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.system.dto.SysDictDataCreateDTO;
import com.quickboot.system.dto.SysDictDataQueryDTO;
import com.quickboot.system.dto.SysDictDataUpdateDTO;
import com.quickboot.system.entity.SysDictData;
import com.quickboot.system.vo.SysDictDataVO;

import java.util.List;

/**
 * 字典数据服务接口
 */
public interface SysDictDataService extends IService<SysDictData> {

    Long createDictData(SysDictDataCreateDTO dto);

    void updateDictData(SysDictDataUpdateDTO dto);

    void deleteDictData(Long id);

    SysDictDataVO getDictDataById(Long id);

    PageResult<SysDictDataVO> pageDictDatas(SysDictDataQueryDTO dto);

    /** 根据字典类型查询字典数据 */
    List<SysDictDataVO> listByDictType(String dictType);
}
