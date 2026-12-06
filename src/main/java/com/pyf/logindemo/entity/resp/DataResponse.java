package com.pyf.logindemo.entity.resp;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel
//@JsonInclude(JsonInclude.Include.NON_NULL)
public final class DataResponse<T> extends BaseResponse {

    @ApiModelProperty(value = "返回的内容")
    private T data;

    private DataResponse(T data) {
        super(AppStatus.SUCCESS);
        this.data = data;
    }

    private DataResponse(AppStatus appStatus, T data) {
        super(appStatus);
        this.data = data;
    }

    private DataResponse(int code, String msg) {
        super(code,msg);
    }

    public static <T> DataResponse<T> of(T data) {
        return new DataResponse<>(data);
    }

    public static <T> DataResponse<T> of(AppStatus appStatus, T data) {
        return new DataResponse<>(appStatus, data);
    }

    public static <T> DataResponse<T> of(int code,String msg) {
        return new DataResponse(code,msg);
    }
}

