package com.pyf.logindemo.entity.resp;

public enum AppStatus {
    /**
     * 请求成功
     */
    SUCCESS(0, "success"),
    /**
     * 内部错误
     */
    INTERNAL_SERVER_ERROR(1, "internal server error"),
    /**
     * 重复提交错误
     */
    RESUBMIT_ERROR(2, "resubmit error"),
    /**
     * 未鉴权
     */
    UNAUTHORIZED(401, "unauthorized"),

    /**
     * 鉴权失败
     */
    AUTH_FAILED(403, "auth failed"),

    /**
     * 登录失败，账号密码不正确
     */
    AUTH_LOGIN_BAD_CREDENTIALS(101, "登录失败，账号密码不正确"),

    /**
     * 登录失败，未知原因
     */
    AUTH_LOGIN_FAIL_UNKNOWN(102, "登录失败"),

    /**
     * 登录失败，无此用户
     */
    AUTH_LOGIN_FAIL_NO_USER(103, "登录失败，无此用户"),

    /**
     * 下载失败
     */
    DOWNLOAD_FAILED(1001, "download file failed"),

    /**
     * 新增失败
     */
    INSERT_FAILED(1002, "insert failed"),

    /**
     * 更新失败
     */
    UPDATE_FAILED(1003, "update failed"),

    /**
     * 请求错误
     */
    BAD_REQUEST(2001, "request error"),

    /**
     * 缺少必要参数
     */
    LACK_NECESSARY_PARAMETER(2002, "lack necessary parameter"),

    /**
     * 参数校验错误
     */
    PARAMETER_ERROR(2003, "parameter error"),

    /**
     * 无对应实体
     */
    NO_ENTITY(2004, "no such entity is existed"),

    /**
     * 请求签名验证
     */
    VERIFY_SIGNATURE_ERROR(2005, "请求签名验证错误"),

    /**
     * 请求IP白名单验证
     */
    VERIFY_IP_WHITELIST_ERROR(2006, "请求IP不在白名单"),

    /**
     * 请求随机字符串重复
     */
    VERIFY_NONCESTR_REPEAT_ERROR(2007, "请求重复"),

    /**
     * jsCode error
     */
    JS_CODE_ERROR(3001, "js code error"),

    /**
     * 手机号码不正确
     */
    MOBILE_INVALIDATE(3002, "手机号码不正确"),

    /**
     * 运输任务单状态不符合逻辑异常
     */
    TRANSPORT_BILL_STATUS_ERROR(3003, "运输任务单状态不符合逻辑异常"),

    /**
     * 车辆在当前大区处于黑名单状态
     */
    VEHICLE_BIG_AREA_BLACKLIST(3004, "车辆在黑名单里面"),

    /**
     * 运输单无效
     */
    TRANSPORTBILL_INVALID_ERROR(3005, "运输单无效"),

    /**
     * 业务逻辑错误
     */
    LOGIC_ERROR(3006, "业务逻辑错误"),


    /**
     * 请求成功
     */
    API_SUCCESS(200, ""),
    ;

    private int code;
    private String msg;

    AppStatus(int code, String msg) {
        this.msg = msg;
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public int getCode() {
        return code;
    }
}
