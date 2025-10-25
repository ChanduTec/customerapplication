package com.customer.info.customerapplication.wallmartfeignconfig;


import com.customer.info.customerapplication.commons.WalMartResponseStatus;
import com.customer.info.customerapplication.commons.WalmartProperties;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "WALLMARTAPPLICATION")
public interface WalmartFeignClient {

    @GetMapping(value = "/welcome/{name}")
    public WalMartResponseStatus greetMsg(@PathVariable("name") String name);


    @GetMapping(value = "/listOfData")
    WalMartResponseStatus<List<WalmartProperties>> getAllWalmartProducts();
}
