package com.customer.info.customerapplication.commons;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerResponseData {

    private Integer code;

    private String status;

    private String message;

    private Object data;

    private String errors;

}
