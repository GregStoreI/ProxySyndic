package com.solutions.ProxySyndic.model.response;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.experimental.SuperBuilder;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@SuperBuilder
@JsonInclude
public class Response {

    protected LocalDateTime timeStamp;
    protected  int statusCode;
    protected HttpStatus status;
    protected String reason;
    protected String message;
    protected String devMessage;
    protected Map<?, ?> data;

    public Response(String status, Integer code, String message, Integer httpStatus) {
    }

    public Response(ResponseCode responseCode) {
    }

    public Response(Response response) {
    }
}
