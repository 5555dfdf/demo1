package com.example.demo.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result {
    private Integer code;
    private String message;

    // 静态方法，方便返回成功结果
    public static Result success(String msg) {
        return new Result(200, msg);
    }
}