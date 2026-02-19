package com.quickboot.system.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.quickboot.common.core.constant.RedisKeyConstants;
import com.quickboot.common.core.enums.BusinessExceptionEnum;
import com.quickboot.common.core.exception.BusinessException;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.mybatis.util.PageUtils;
import com.quickboot.system.convert.SysDictTypeConvert;
import com.quickboot.system.dto.SysDictTypeCreateDTO;
import com.quickboot.system.dto.SysDictTypeQueryDTO;
import com.quickboot.system.dto.SysDictTypeUpdateDTO;
import com.quickboot.system.entity.SysDictData;
import com.quickboot.system.entity.SysDictType;
import com.quickboot.system.mapper.SysDictDataMapper;
import com.quickboot.system.mapper.SysDictTypeMapper;
import com.quickboot.system.service.SysDictTypeService;
import com.quickboot.system.vo.SysDictTypeVO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

/**
 * 字典类型服务实现
 */
@Service
@RequiredArgsConstructor
public class SysDictTypeServiceImpl extends ServiceImpl<SysDictTypeMapper, SysDictType>
        implements SysDictTypeService {

    private final SysDictTypeConvert dictTypeConvert;
    private final SysDictDataMapper dictDataMapper;
    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createDictType(SysDictTypeCreateDTO dto) {
        long count = lambdaQuery().eq(SysDictType::getDictType, dto.getDictType()).count();
        if (count > 0) {
            throw new BusinessException(BusinessExceptionEnum.DICT_TYPE_EXISTS);
        }
        SysDictType dictType = dictTypeConvert.toEntity(dto);
        if (dictType.getStatus() == null) {
            dictType.setStatus(1);
        }
        save(dictType);
        return dictType.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDictType(SysDictTypeUpdateDTO dto) {
        SysDictType dictType = getById(dto.getId());
        if (dictType == null) {
            throw new BusinessException(BusinessExceptionEnum.DICT_TYPE_NOT_FOUND);
        }
        // 检查唯一性（排除自身）
        long count = lambdaQuery()
                .eq(SysDictType::getDictType, dto.getDictType())
                .ne(SysDictType::getId, dto.getId())
                .count();
        if (count > 0) {
            throw new BusinessException(BusinessExceptionEnum.DICT_TYPE_EXISTS);
        }
        String oldDictType = dictType.getDictType();
        dictTypeConvert.updateEntity(dto, dictType);
        updateById(dictType);
        // 清除缓存
        redisTemplate.delete(RedisKeyConstants.DICT_PREFIX + oldDictType);
        if (!oldDictType.equals(dto.getDictType())) {
            redisTemplate.delete(RedisKeyConstants.DICT_PREFIX + dto.getDictType());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteDictType(Long id) {
        SysDictType dictType = getById(id);
        if (dictType == null) {
            throw new BusinessException(BusinessExceptionEnum.DICT_TYPE_NOT_FOUND);
        }
        // 删除关联的字典数据
        dictDataMapper.delete(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<SysDictData>()
                        .eq(SysDictData::getDictType, dictType.getDictType()));
        removeById(id);
        // 清除缓存
        redisTemplate.delete(RedisKeyConstants.DICT_PREFIX + dictType.getDictType());
    }

    @Override
    public SysDictTypeVO getDictTypeById(Long id) {
        SysDictType dictType = getById(id);
        if (dictType == null) {
            throw new BusinessException(BusinessExceptionEnum.DICT_TYPE_NOT_FOUND);
        }
        return dictTypeConvert.toVO(dictType);
    }

    @Override
    public PageResult<SysDictTypeVO> pageDictTypes(SysDictTypeQueryDTO dto) {
        Page<SysDictType> page = lambdaQuery()
                .like(StrUtil.isNotBlank(dto.getDictName()), SysDictType::getDictName, dto.getDictName())
                .like(StrUtil.isNotBlank(dto.getDictType()), SysDictType::getDictType, dto.getDictType())
                .eq(dto.getStatus() != null, SysDictType::getStatus, dto.getStatus())
                .orderByDesc(SysDictType::getCreateTime)
                .page(PageUtils.toPage(dto));
        List<SysDictTypeVO> voList = dictTypeConvert.toVOList(page.getRecords());
        return new PageResult<>(page.getTotal(), voList);
    }
}
