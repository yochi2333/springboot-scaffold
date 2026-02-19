package com.quickboot.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.system.dto.SysConfigCreateDTO;
import com.quickboot.system.dto.SysConfigQueryDTO;
import com.quickboot.system.dto.SysConfigUpdateDTO;
import com.quickboot.system.entity.SysConfig;
import com.quickboot.system.vo.SysConfigVO;

/**
 * 参数配置服务接口
 */
public interface SysConfigService extends IService<SysConfig> {

    Long createConfig(SysConfigCreateDTO dto);

    void updateConfig(SysConfigUpdateDTO dto);

    void deleteConfig(Long id);

    SysConfigVO getConfigById(Long id);

    PageResult<SysConfigVO> pageConfigs(SysConfigQueryDTO dto);

    /** 根据参数键名查询参数值 */
    String getConfigValueByKey(String configKey);
}
