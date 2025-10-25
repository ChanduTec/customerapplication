package com.customer.info.customerapplication.exception;

public class WalmartProductsUnavailableException extends RuntimeException {

    public WalmartProductsUnavailableException() {
        super();
    }

    public WalmartProductsUnavailableException(String message) {
        super(message);
    }
}
