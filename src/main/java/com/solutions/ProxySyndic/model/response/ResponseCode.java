package com.solutions.ProxySyndic.model.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@Getter
public enum ResponseCode {

    /**
     * DEFAULT RESPONSE CODES
     */
    OK(Status.SUCCESS, 0, null, HttpStatus.OK),

    CREATED(Status.SUCCESS, 0, null, HttpStatus.CREATED),
    
    NOT_FOUND(Status.ERROR, 1, "The requested resource cannot be found", HttpStatus.NOT_FOUND),
    
    DUPLICATE_USER_EMAIL_ADDRESS(Status.ERROR, 2, "An existing user with the provided email address was found.", HttpStatus.CONFLICT),
    
    MAIL_SENDER_CONFIG_MISSING(Status.ERROR, 3, "The Java Mail Sender Configs cannot be found", HttpStatus.NOT_FOUND),
    
    INVALID_EMAIL_ADDRESS (Status.ERROR, 4, "Please enter a valid email address.", HttpStatus.BAD_REQUEST),

    INVALID_CONTAINER_REQUEST (Status.ERROR, 4, "Please enter valid info.", HttpStatus.BAD_REQUEST),
    
    UNAUTHORIZED(Status.ERROR, 5, "Invalid or missing authorization details", HttpStatus.UNAUTHORIZED),
    
    USER_EMAIL_NOT_FOUND(Status.ERROR, 6, "The user with the specified email cannot be found", HttpStatus.NOT_FOUND),
	
    DUPLICATE_COMPANY_EMAIL(Status.ERROR, 7, "An existing company with the provided email address was found.", HttpStatus.CONFLICT),

    DUPLICATE_ORDER_NUMBER(Status.ERROR, 8, "An existing order with the provided order number was found.", HttpStatus.CONFLICT),
    
    ORDER_NUMBER_NOT_FOUND(Status.ERROR, 9, "The order with the specified order number cannot be found", HttpStatus.NOT_FOUND),
	
    COMPANY_EMAIL_NOT_FOUND(Status.ERROR, 10, "The company with the specified email cannot be found", HttpStatus.NOT_FOUND),
    
    DUPLICATE_CONTAINER_NUMBER(Status.ERROR, 11, "An existing Container with the provided container number was found.", HttpStatus.CONFLICT),

    DUPLICATE_UNIT_NUMBER(Status.ERROR, 11, "An existing Container with the provided container number was found.", HttpStatus.CONFLICT),

    CONTAINER_NUMBER_NOT_FOUND(Status.ERROR, 12, "The container with the specified container number cannot be found", HttpStatus.NOT_FOUND),
    
    QR_CODE_GENERATION_FAILED(Status.ERROR, 13, "Something went wrong while generating the QR Code", HttpStatus.INTERNAL_SERVER_ERROR),
	
    INTERNAL_SERVER_ERROR(Status.ERROR, 999, "There seems to be trouble processing your request, please try again", HttpStatus.INTERNAL_SERVER_ERROR);
	

    private final String status;

    private final int code;

    private final String message;

    private final HttpStatus httpStatus;

    private static class Status {

        public static final String SUCCESS = "Success";

        public static final String ERROR = "Error";

    }
}
