package com.quickboot.system.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.quickboot.common.core.constant.RedisKeyConstants;
import com.quickboot.common.core.enums.BusinessExceptionEnum;
import com.quickboot.common.core.exception.BusinessException;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.mybatis.util.PageUtils;
import com.quickboot.system.convert.SysDictDataConvert;
import com.quickboot.system.dto.SysDictDataCreateDTO;
import com.quickboot.system.dto.SysDictDataQueryDTO;
import com.quickboot.system.dto.SysDictDataUpdateDTO;
import com.quickboot.system.entity.SysDictData;
import com.quickboot.system.mapper.SysDictDataMapper;
import com.quickboot.system.service.SysDictDataService;
import com.quickboot.system.vo.SysDictDataVO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 字典数据服务实现
 */
@Service
@RequiredArgsConstructor
public class SysDictDataServiceImpl extends ServiceImpl<SysDictDataMapper, SysDictData>
        implements SysDictDataService {

    private final SysDictDataConvert dictDataConvert;
    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createDictData(SysDictDataCreateDTO dto) {
        SysDictData dictData = dictDataConvert.toEntity(dto);
        if (dictData.getSort() == null) {
            dictData.setSort(0);
        }
        if (dictData.getStatus() == null) {
            dictData.setStatus(1);
        }
        save(dictData);
        // 清除缓存
        redisTemplate.delete(RedisKeyConstants.DICT_PREFIX + dto.getDictType());
        return dictData.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDictData(SysDictDataUpdateDTO dto) {
        SysDictData dictData = getById(dto.getId());
        if (dictData == null) {
            throw new BusinessException(BusinessExceptionEnum.DICT_DATA_NOT_FOUND);
        }
        String oldDictType = dictData.getDictType();
        dictDataConvert.updateEntity(dto, dictData);
        updateById(dictData);
        // 清除缓存
        redisTemplate.delete(RedisKeyConstants.DICT_PREFIX + oldDictType);
        if (!oldDictType.equals(dto.getDictType())) {
            redisTemplate.delete(RedisKeyConstants.DICT_PREFIX + dto.getDictType());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteDictData(Long id) {
        SysDictData dictData = getById(id);
        if (dictData == null) {
            throw new BusinessException(BusinessExceptionEnum.DICT_DATA_NOT_FOUND);
        }
        removeById(id);
        // 清除缓存
        redisTemplate.delete(RedisKeyConstants.DICT_PREFIX + dictData.getDictType());
    }

    @Override
    public SysDictDataVO getDictDataById(Long id) {
        SysDictData dictData = getById(id);
        if (dictData == null) {
            throw new BusinessException(BusinessExceptionEnum.DICT_DATA_NOT_FOUND);
        }
        return dictDataConvert.toVO(dictData);
    }

    @Override
    public PageResult<SysDictDataVO> pageDictDatas(SysDictDataQueryDTO dto) {
        Page<SysDictData> page = lambdaQuery()
                .eq(StrUtil.isNotBlank(dto.getDictType()), SysDictData::getDictType, dto.getDictType())
                .like(StrUtil.isNotBlank(dto.getDictLabel()), SysDictData::getDictLabel, dto.getDictLabel())
                .eq(dto.getStatus() != null, SysDictData::getStatus, dto.getStatus())
                .orderByAsc(SysDictData::getSort)
                .page(PageUtils.toPage(dto));
        List<SysDictDataVO> voList = dictDataConvert.toVOList(page.getRecords());
        return new PageResult<>(page.getTotal(), voList);
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<SysDictDataVO> listByDictType(String dictType) {
        String cacheKey = RedisKeyConstants.DICT_PREFIX + dictType;
        // 先从缓存获取
        Object cached = redisTemplate.opsForValue().get(cacheKey);
        if (cached != null) {
            return (List<SysDictDataVO>) cached;
        }
        // 查询数据库
        List<SysDictData> list = lambdaQuery()
                .eq(SysDictData::getDictType, dictType)
                .eq(SysDictData::getStatus, 1)
                .orderByAsc(SysDictData::getSort)
                .list();
        List<SysDictDataVO> voList = dictDataConvert.toVOList(list);
        // 存入缓存（30分钟过期）
        redisTemplate.opsForValue().set(cacheKey, voList, 30, TimeUnit.MINUTES);
        return voList;
    }
}
