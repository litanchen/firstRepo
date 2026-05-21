package com.example.demo.common.result;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result<T> {
    private Integer code;// 业务代码
    private String message;// 提示信息
    private T data;// 业务数据

    // 成功-带数据
    public static <T> Result<T> success(T data) {
        return new Result<T>(200, "success", data);
    }
    // 成功-无数据
    public static <T> Result<T> success() {
        return new Result<T>(200, "success", null);
    }
    // 成功-自定义提示信息
    public static <T> Result<T> success(String message, T data) {
        return new Result<T>(200, message, data);
    }
    // 失败-自定义提示
    public static <T> Result<T> fail(String msg) {
        return new Result<T>(500, msg, null);
    }
    // 失败-自定义业务代码和提示信息
    public static <T> Result<T> fail(Integer code, String msg) {
        return new Result<T>(code, msg, null);
    }


}
