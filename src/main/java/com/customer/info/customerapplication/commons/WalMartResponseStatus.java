package com.customer.info.customerapplication.commons;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class WalMartResponseStatus<T> {

   List<WalmartProperties> walmartPropertiesList;

    private Integer productAge;

    private Integer responseCode;

    private String responseStatus;

    private String responseMessage;

    private T responseData;
}
