package com.quickboot.common.core.exception;

import com.quickboot.common.core.enums.BusinessExceptionEnum;
import lombok.Getter;

/**
 * 业务异常
 */
@Getter
public class BusinessException extends RuntimeException {

    private final int code;
    private final String msg;

    public BusinessException(BusinessExceptionEnum exEnum) {
        super(exEnum.getMsg());
        this.code = exEnum.getCode();
        this.msg = exEnum.getMsg();
    }

    public BusinessException(int code, String msg) {
        super(msg);
        this.code = code;
        this.msg = msg;
    }
}
