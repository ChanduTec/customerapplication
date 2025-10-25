package com.customer.info.customerapplication.serviceImpl;

import com.customer.info.customerapplication.commons.WalMartResponseStatus;
import com.customer.info.customerapplication.commons.WalmartProperties;
import com.customer.info.customerapplication.exception.WalmartProcessedIssue;
import com.customer.info.customerapplication.exception.WalmartProductsUnavailableException;
import com.customer.info.customerapplication.exception.WalmartUrlIssue;
import com.customer.info.customerapplication.service.CustomerService;
import com.customer.info.customerapplication.wallmartfeignconfig.WalmartFeignClient;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final WalmartFeignClient walmartFeignClient;

    private final ObjectMapper objectMapper;


    @Override
    public WalMartResponseStatus getGretMsg(String name) {
        if (name.isEmpty())
            throw new WalmartUrlIssue("Please provide the Valid Url");

        WalMartResponseStatus walMartResponseStatus1 = walmartFeignClient.greetMsg(name);

        // WalMartResponseStatus walMartResponseStatus = objectMapper.convertValue(walMartResponseStatus1, WalMartResponseStatus.class);
        if (Objects.isNull(walMartResponseStatus1))
            throw new WalmartProcessedIssue("Data Mapping issue is happened");
        return WalMartResponseStatus.builder().responseData(walMartResponseStatus1).responseCode(HttpStatus.OK.value()).build();
    }

    @Override
    public WalMartResponseStatus<List<WalmartProperties>> walmartPropertiesList() {
        WalMartResponseStatus<List<WalmartProperties>> response = walmartFeignClient.getAllWalmartProducts();

        if (response == null || response.getResponseData() == null || response.getResponseData().isEmpty()) {
            throw new WalmartProductsUnavailableException("No Walmart products available at the moment.");
        }
        return WalMartResponseStatus.<List<WalmartProperties>>builder()
                .responseCode(HttpStatus.OK.value())
                .responseStatus("SUCCESS")
                .responseMessage("Fetched Walmart products successfully.")
                .responseData(response.getResponseData())
                .build();
    }
}
