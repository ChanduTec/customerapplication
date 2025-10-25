package com.customer.info.customerapplication.exception;

public class WalmartProcessedIssue extends RuntimeException {

    public WalmartProcessedIssue() {
    }

    public WalmartProcessedIssue(String message) {
        super(message);
    }
}
