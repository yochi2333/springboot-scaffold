package com.quickboot.system.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.quickboot.common.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 通知公告实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_notice")
public class SysNotice extends BaseEntity {

    /** 公告标题 */
    private String noticeTitle;

    /** 公告类型: 1=通知, 2=公告 */
    private String noticeType;

    /** 公告内容 */
    private String noticeContent;

    /** 状态: 0=关闭, 1=正常 */
    private Integer status;

    /** 创建者 */
    private String createBy;
}
