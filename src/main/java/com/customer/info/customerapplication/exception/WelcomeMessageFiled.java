package com.customer.info.customerapplication.exception;

public class WelcomeMessageFiled extends RuntimeException {

    public WelcomeMessageFiled(){
        super();
    }

    public WelcomeMessageFiled(String message){
        super(message);
    }

}
