package com.quickboot.system.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.quickboot.common.core.enums.BusinessExceptionEnum;
import com.quickboot.common.core.exception.BusinessException;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.mybatis.util.PageUtils;
import com.quickboot.system.convert.SysNoticeConvert;
import com.quickboot.system.dto.SysNoticeCreateDTO;
import com.quickboot.system.dto.SysNoticeQueryDTO;
import com.quickboot.system.dto.SysNoticeUpdateDTO;
import com.quickboot.system.entity.SysNotice;
import com.quickboot.system.entity.SysUser;
import com.quickboot.system.mapper.SysNoticeMapper;
import com.quickboot.system.mapper.SysUserMapper;
import com.quickboot.system.service.SysNoticeService;
import com.quickboot.system.vo.SysNoticeVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 通知公告服务实现
 */
@Service
@RequiredArgsConstructor
public class SysNoticeServiceImpl extends ServiceImpl<SysNoticeMapper, SysNotice>
        implements SysNoticeService {

    private final SysNoticeConvert noticeConvert;
    private final SysUserMapper userMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createNotice(SysNoticeCreateDTO dto) {
        SysNotice notice = noticeConvert.toEntity(dto);
        if (notice.getStatus() == null) {
            notice.setStatus(1);
        }
        // 设置创建者
        try {
            Long userId = StpUtil.getLoginIdAsLong();
            SysUser user = userMapper.selectById(userId);
            if (user != null) {
                notice.setCreateBy(user.getUsername());
            }
        } catch (Exception ignored) {
        }
        save(notice);
        return notice.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateNotice(SysNoticeUpdateDTO dto) {
        SysNotice notice = getById(dto.getId());
        if (notice == null) {
            throw new BusinessException(BusinessExceptionEnum.NOTICE_NOT_FOUND);
        }
        noticeConvert.updateEntity(dto, notice);
        updateById(notice);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteNotice(Long id) {
        SysNotice notice = getById(id);
        if (notice == null) {
            throw new BusinessException(BusinessExceptionEnum.NOTICE_NOT_FOUND);
        }
        removeById(id);
    }

    @Override
    public SysNoticeVO getNoticeById(Long id) {
        SysNotice notice = getById(id);
        if (notice == null) {
            throw new BusinessException(BusinessExceptionEnum.NOTICE_NOT_FOUND);
        }
        return noticeConvert.toVO(notice);
    }

    @Override
    public PageResult<SysNoticeVO> pageNotices(SysNoticeQueryDTO dto) {
        Page<SysNotice> page = lambdaQuery()
                .like(StrUtil.isNotBlank(dto.getNoticeTitle()), SysNotice::getNoticeTitle, dto.getNoticeTitle())
                .eq(StrUtil.isNotBlank(dto.getNoticeType()), SysNotice::getNoticeType, dto.getNoticeType())
                .like(StrUtil.isNotBlank(dto.getCreateBy()), SysNotice::getCreateBy, dto.getCreateBy())
                .orderByDesc(SysNotice::getCreateTime)
                .page(PageUtils.toPage(dto));
        List<SysNoticeVO> voList = noticeConvert.toVOList(page.getRecords());
        return new PageResult<>(page.getTotal(), voList);
    }
}
