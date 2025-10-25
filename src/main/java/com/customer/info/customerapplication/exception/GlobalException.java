package com.customer.info.customerapplication.exception;

import com.customer.info.customerapplication.commons.CustomerResponseData;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@ControllerAdvice
public class GlobalException {


    private CustomerResponseData processedException(Integer code, String status, String message, String error) {

        return CustomerResponseData.builder().code(code).status(status).message(message).errors(error).build();
    }

    @ExceptionHandler(ObjectNotCreated.class)
    private ResponseEntity<?> objectNotCreated(ObjectNotCreated objectNotCreated) {

        CustomerResponseData customerResponseData = processedException(HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase(), objectNotCreated.getMessage(), objectNotCreated.getLocalizedMessage());

        return new ResponseEntity<>(customerResponseData, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(WelcomeMessageFiled.class)
    private ResponseEntity<?> welcomeMsgIssue(WelcomeMessageFiled welcomeMessageFiled) {

        CustomerResponseData customerResponseData = processedException(HttpStatus.UPGRADE_REQUIRED.value(), "Very bad", "give proper data", "Not valid id to send the request");

        return new ResponseEntity<>(customerResponseData, HttpStatus.BAD_GATEWAY);
    }

    @ExceptionHandler(WalmartProcessedIssue.class)
    public ResponseEntity<?> handleProcessedIssue(WalmartProcessedIssue walmartProcessedIssue) {
        CustomerResponseData customerResponseData = processedException(HttpStatus.BAD_REQUEST.value(), walmartProcessedIssue.getLocalizedMessage(), "Mapping Getting issue", walmartProcessedIssue.getMessage());
        return new ResponseEntity<>(customerResponseData, HttpStatus.BAD_GATEWAY);
    }

    @ExceptionHandler(Exception.class)
    private ResponseEntity<?> objectNotCreated(Exception exception) {
        CustomerResponseData customerResponseData = processedException(HttpStatus.BAD_REQUEST.value(), exception.getLocalizedMessage(), exception.getCause().toString(), exception.getMessage());
        return new ResponseEntity<>(customerResponseData, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(WalmartProductsUnavailableException.class)
    private ResponseEntity<?> handleWalmartNoData(WalmartProductsUnavailableException walmartProductsUnavailableException) {
        CustomerResponseData customerResponseData = processedException(HttpStatus.NO_CONTENT.value(), walmartProductsUnavailableException.getLocalizedMessage(), walmartProductsUnavailableException.getMessage(), walmartProductsUnavailableException.getCause().toString());
        return new ResponseEntity<>(customerResponseData, HttpStatus.BAD_REQUEST);
    }

}
