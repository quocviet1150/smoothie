package com.vietnq.smoothie.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SmoothieException extends Exception {
    private static final long serialVersionUID = 330277008616624624L;
    private String errorCode;

    public SmoothieException(String errorCode) {
        super(errorCode);
        this.errorCode = errorCode;
    }

    public SmoothieException() {
        super();
    }

    public SmoothieException(Exception e) {
        super(e);
    }

    public SmoothieException(String code, Exception e) {
        super(e);
        this.errorCode = code;
    }
}
