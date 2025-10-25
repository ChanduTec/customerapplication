package com.customer.info.customerapplication.service;

import com.customer.info.customerapplication.commons.WalMartResponseStatus;
import com.customer.info.customerapplication.commons.WalmartProperties;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface CustomerService {

    WalMartResponseStatus getGretMsg(String name);

    WalMartResponseStatus<List<WalmartProperties>> walmartPropertiesList();
}
