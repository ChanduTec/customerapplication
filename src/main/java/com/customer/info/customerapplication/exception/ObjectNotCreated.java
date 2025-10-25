package com.customer.info.customerapplication.exception;

import org.springframework.stereotype.Component;

@Component
public class ObjectNotCreated  extends  RuntimeException{


    private ObjectNotCreated(){
        super();
    }

    private ObjectNotCreated(String message){
        super(message);
    }

}
