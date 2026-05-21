package com.example.demo.common.exception;

import com.example.demo.common.enums.ResultCodeEnum;

//自定义业务异常
public class BusinessException extends RuntimeException {
    private Integer code;
    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }
    public BusinessException(String message) {
        super(message);
        this.code = 500;
    }
    public BusinessException(ResultCodeEnum  resultCodeEnum) {
        this(resultCodeEnum.getCode(), resultCodeEnum.getMessage());
    }
    public Integer  getCode() {
        return code;
    }
}
