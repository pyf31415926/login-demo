package com.pyf.logindemo.entity.resp;


import cn.hutool.core.util.StrUtil;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;

/**
 * @author xyx
 */
@ApiModel
@Getter
@Setter
@NoArgsConstructor
public class BaseResponse {

    @ApiModelProperty(value = "错误码")
    private Integer code;
    @ApiModelProperty(value = "错误或成功信息")
    private String msg;

    private final static BaseResponse SUCCESS = new BaseResponse(AppStatus.SUCCESS);
    private final static BaseResponse AUTH_FAILED = new BaseResponse(AppStatus.AUTH_FAILED);
    private final static BaseResponse DOWNLOAD_FAILED = new BaseResponse(AppStatus.DOWNLOAD_FAILED);
    private final static BaseResponse RESUBMIT_FAILED = new BaseResponse(AppStatus.RESUBMIT_ERROR);


    public BaseResponse(AppStatus status) {
        this.code = status.getCode();
        this.msg = status.getMsg();
    }

    public BaseResponse(AppException exception) {
        this(exception.getStatus(), StringUtils.isNotEmpty(exception.getMessage()) ? exception.getMessage() :
            String.format(exception.getAppMessage().getMessage(), exception.getArgs()));
    }

    public BaseResponse(AppStatus status, String message) {
        this.code = status.getCode();
        this.msg = StrUtil.isEmpty(message) ? status.getMsg() : message;
    }

    public BaseResponse(AppStatus status, AppMessage appMessage) {
        this.code = status.getCode();
        this.msg = appMessage.getMessage();
    }

    public BaseResponse(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public static BaseResponse success() {
        return SUCCESS;
    }

    public static BaseResponse authFailed() {
        return AUTH_FAILED;
    }

    public static BaseResponse resubmitFailed() {
        return RESUBMIT_FAILED;
    }

    public static BaseResponse downloadFailed() {
        return DOWNLOAD_FAILED;
    }


    /**
     * 错误响应：重载错误信息，传入errorMsg 错误码，参考从枚举AppStatus中获取使用
     *
     * @param errorMsg
     * @return
     */
    @Deprecated
    public static BaseResponse failure(String errorMsg) {
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setCode(AppStatus.PARAMETER_ERROR.getCode());
        baseResponse.setMsg(errorMsg);
        return baseResponse;
    }

    /**
     * 错误响应：重载错误信息，传入errorMsg 错误码，参考从枚举AppStatus中获取使用
     *
     * @param appMessage
     * @param args
     * @return
     */
    public static BaseResponse failure(AppMessage appMessage, Object... args) {
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setCode(AppStatus.PARAMETER_ERROR.getCode());
        baseResponse.setMsg(String.format(appMessage.getMessage(), args));
        return baseResponse;
    }

    /**
     * 错误响应：重载错误信息，传入errorCode和errorMsg 错误码，参考从枚举AppStatus中获取使用
     *
     * @param errorCode
     * @param errorMsg
     * @return
     */
    public static BaseResponse failure(int errorCode, String errorMsg) {
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setCode(errorCode);
        baseResponse.setMsg(errorMsg);
        return baseResponse;
    }


}
