package com.pyf.logindemo.entity.resp;

import lombok.Getter;

/**
 * @author xyx
 */
@Getter
public class AppException extends RuntimeException {

    private AppStatus status;

    private String message;

    private AppMessage appMessage;

    private Object[] args;


    public AppException(AppStatus status, AppMessage appMessage, Object... args) {
        this.status = status;
        this.appMessage = appMessage;
        this.args = args;
    }

    public AppException(AppStatus status, String message, Object... args) {
        this.status = status;
        this.message = message;
        this.args = args;
    }
}
