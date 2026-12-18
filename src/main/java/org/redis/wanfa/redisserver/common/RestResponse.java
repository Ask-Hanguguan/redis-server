package org.redis.wanfa.redisserver.common;

import lombok.Data;

@Data
public class RestResponse<T> {
    private String reslutCode;
    private String resultMsg;
    private T data;

    public RestResponse() {
        this((Object) null);
    }

    public RestResponse(T data) {
        this.reslutCode = "0";
        this.resultMsg = "success";
        this.data = data;
    }

    public static <T> RestResponse<T> ok() {
        return build("200", "success", null);
    }

    public static <T> RestResponse<T> ok(T data) {
        return build("200", "success", data);
    }

    public static <T> RestResponse<T> fail(String message) {
        return build("500", message, null);
    }

    public static <T> RestResponse<T> fail(String code, String message) {
        return build(code, message, null);
    }

    private static <T> RestResponse<T> build(String code, String message, T data) {
        RestResponse<T> r = new RestResponse<>();
        r.setReslutCode(code);
        r.setResultMsg(message);
        r.setData(data);
        return r;
    }
}