package com.solutions.ProxySyndic.model.exception;

import com.solutions.ProxySyndic.model.response.ResponseCode;
import lombok.Getter;

@Getter
public class BaseException extends RuntimeException {

    private static final long serialVersionUID = 7060768256238483563L;

    private final ResponseCode responseCode;

    public BaseException(final ResponseCode responseCode) {
        super(responseCode.getMessage());
        this.responseCode = responseCode;
    }
}
