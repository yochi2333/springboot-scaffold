package com.quickboot.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.system.dto.SysNoticeCreateDTO;
import com.quickboot.system.dto.SysNoticeQueryDTO;
import com.quickboot.system.dto.SysNoticeUpdateDTO;
import com.quickboot.system.entity.SysNotice;
import com.quickboot.system.vo.SysNoticeVO;

/**
 * 通知公告服务接口
 */
public interface SysNoticeService extends IService<SysNotice> {

    Long createNotice(SysNoticeCreateDTO dto);

    void updateNotice(SysNoticeUpdateDTO dto);

    void deleteNotice(Long id);

    SysNoticeVO getNoticeById(Long id);

    PageResult<SysNoticeVO> pageNotices(SysNoticeQueryDTO dto);
}
