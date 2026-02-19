package com.quickboot.system.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.quickboot.common.core.constant.RedisKeyConstants;
import com.quickboot.common.core.enums.BusinessExceptionEnum;
import com.quickboot.common.core.exception.BusinessException;
import com.quickboot.common.core.domain.PageResult;
import com.quickboot.common.mybatis.util.PageUtils;
import com.quickboot.system.convert.SysConfigConvert;
import com.quickboot.system.dto.SysConfigCreateDTO;
import com.quickboot.system.dto.SysConfigQueryDTO;
import com.quickboot.system.dto.SysConfigUpdateDTO;
import com.quickboot.system.entity.SysConfig;
import com.quickboot.system.mapper.SysConfigMapper;
import com.quickboot.system.service.SysConfigService;
import com.quickboot.system.vo.SysConfigVO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 参数配置服务实现
 */
@Service
@RequiredArgsConstructor
public class SysConfigServiceImpl extends ServiceImpl<SysConfigMapper, SysConfig>
        implements SysConfigService {

    private final SysConfigConvert configConvert;
    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createConfig(SysConfigCreateDTO dto) {
        long count = lambdaQuery().eq(SysConfig::getConfigKey, dto.getConfigKey()).count();
        if (count > 0) {
            throw new BusinessException(BusinessExceptionEnum.CONFIG_KEY_EXISTS);
        }
        SysConfig config = configConvert.toEntity(dto);
        if (config.getConfigType() == null) {
            config.setConfigType("N");
        }
        save(config);
        return config.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateConfig(SysConfigUpdateDTO dto) {
        SysConfig config = getById(dto.getId());
        if (config == null) {
            throw new BusinessException(BusinessExceptionEnum.CONFIG_NOT_FOUND);
        }
        // 检查唯一性（排除自身）
        long count = lambdaQuery()
                .eq(SysConfig::getConfigKey, dto.getConfigKey())
                .ne(SysConfig::getId, dto.getId())
                .count();
        if (count > 0) {
            throw new BusinessException(BusinessExceptionEnum.CONFIG_KEY_EXISTS);
        }
        String oldConfigKey = config.getConfigKey();
        configConvert.updateEntity(dto, config);
        updateById(config);
        // 清除缓存
        redisTemplate.delete(RedisKeyConstants.CONFIG_PREFIX + oldConfigKey);
        if (!oldConfigKey.equals(dto.getConfigKey())) {
            redisTemplate.delete(RedisKeyConstants.CONFIG_PREFIX + dto.getConfigKey());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteConfig(Long id) {
        SysConfig config = getById(id);
        if (config == null) {
            throw new BusinessException(BusinessExceptionEnum.CONFIG_NOT_FOUND);
        }
        removeById(id);
        // 清除缓存
        redisTemplate.delete(RedisKeyConstants.CONFIG_PREFIX + config.getConfigKey());
    }

    @Override
    public SysConfigVO getConfigById(Long id) {
        SysConfig config = getById(id);
        if (config == null) {
            throw new BusinessException(BusinessExceptionEnum.CONFIG_NOT_FOUND);
        }
        return configConvert.toVO(config);
    }

    @Override
    public PageResult<SysConfigVO> pageConfigs(SysConfigQueryDTO dto) {
        Page<SysConfig> page = lambdaQuery()
                .like(StrUtil.isNotBlank(dto.getConfigName()), SysConfig::getConfigName, dto.getConfigName())
                .like(StrUtil.isNotBlank(dto.getConfigKey()), SysConfig::getConfigKey, dto.getConfigKey())
                .eq(StrUtil.isNotBlank(dto.getConfigType()), SysConfig::getConfigType, dto.getConfigType())
                .orderByDesc(SysConfig::getCreateTime)
                .page(PageUtils.toPage(dto));
        List<SysConfigVO> voList = configConvert.toVOList(page.getRecords());
        return new PageResult<>(page.getTotal(), voList);
    }

    @Override
    public String getConfigValueByKey(String configKey) {
        String cacheKey = RedisKeyConstants.CONFIG_PREFIX + configKey;
        // 先从缓存获取
        Object cached = redisTemplate.opsForValue().get(cacheKey);
        if (cached != null) {
            return cached.toString();
        }
        // 查询数据库
        SysConfig config = lambdaQuery()
                .eq(SysConfig::getConfigKey, configKey)
                .one();
        if (config == null) {
            return null;
        }
        // 存入缓存（30分钟过期）
        redisTemplate.opsForValue().set(cacheKey, config.getConfigValue(), 30, TimeUnit.MINUTES);
        return config.getConfigValue();
    }
}
