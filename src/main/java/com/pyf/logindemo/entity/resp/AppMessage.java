package com.pyf.logindemo.entity.resp;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum AppMessage {

//====== 重要的事情说3遍!!!用这个枚举时先看一遍有没有已存在的或者符合自己需要的，没有才新增，不要像mapper里面相同的功能写几个重复的方法 =====

    SUCCESS("成功"),
    NO_LOGIN("未登录，请登录！"),
    LOGIN_TIME_OUT("未登录或者登录已过期，请登录！"),
    NO_LOGIN_LOGIN_TIME_OUT("未登录或者登录已过期，请登录！"),
    MC_MUST_HAVE_PRICE("物料的市场价、牌价、参考牌价在类型为产品时，必须有值！"),
    MC_NAME_DUPLICATE("物料的名称重复，请重新命名！"),
    RESET_PASSWORD_FAIL("重置密码失败！"),
    CUSTOMER_MANAGEMENT_DOWNLOAD_FAIL("客户管理列表下载失败！"),
    CUSTOMER_NAME_DUPLICATE("客户名称已经存在，请重新设置！"),
    CUSTOMER_USERNAME_DUPLICATE("登录账号已经存在，请重新设置！"),
    NO_SUPPLY_CHAIN("没有此供应链！"),
    HAVE_SALE_PLAN_RELATION("存在关联销售计划，严禁删除！"),
    EXPORT_FAILURE("导出失败"),
    DATA_CHANGE_REFRESH_SUBMIT("数据已发生变化，请刷新后重新提交"),
    ACCOUNT_EXCEPTION("账户异常"),
    MC_PRICE_HISTORY_DOWNLOAD_FAIL("物料价格历史下载失败！"),
    PRICE_NOT_CHANGE("牌价价格与原来一样，请变更价格后重试！"),
    EFFECTIVE_PRESET_PRICE_CANNOT_EDITED("已生效的预设价格数据不能编辑！"),
    EFFECTIVE_PRESET_PRICE_CANNOT_DELETED("已生效的预设价格数据不能删除！"),
    NOT_FIND_PRESET_PRICE_RECORD("未找到预设价格记录！"),
    EFFECTIVE_DATE_SMALLER_THAN_CURRENT_DATE("生效日期比当前日期小！"),
    PRESET_PRICE_EFFECTIVE_DATE_CONFLICTS_WITH_EXISTING_DATA_EFFECTIVE_TIME_PERIOD("预设价格生效日期与已存在的预设价格数据生效时间段冲突！"),
    NOT_FIND_CLIENT_SERVICE_CONFIG("查询不到该客户的客户服务配置信息！"),

    INFORMATION_NOT_EXIST("大屏信息部存在！"),
    ;

    private String message;
}
