package com.zombie.business.resp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 通用返回
 *
 * @author XiePeiXun
 * @since 2025/10/17 14:24
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class CommonResponse <T> {
    private int code;
    private T data;
    public static <T> CommonResponse<T> success(T data) {
        return new CommonResponse<T>(200,data);
    }
}
