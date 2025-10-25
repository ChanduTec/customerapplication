package com.customer.info.customerapplication.commons;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WalmartProperties {

    private Integer walmartId;


    private String productName;


    private String productAddress;


    private Double productCost;


    private Boolean productAvilabulity;


    private Integer productCount;


    private String productAuthorizedBy;
}
