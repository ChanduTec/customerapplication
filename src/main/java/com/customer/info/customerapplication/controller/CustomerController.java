package com.customer.info.customerapplication.controller;

import com.customer.info.customerapplication.commons.WalMartResponseStatus;
import com.customer.info.customerapplication.commons.WalmartProperties;
import com.customer.info.customerapplication.exception.WalmartProcessedIssue;
import com.customer.info.customerapplication.exception.WelcomeMessageFiled;
import com.customer.info.customerapplication.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Customer API", description = "Endpoints for Customer registration, login and profile management")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping(value = "/welcome/{id}")
    public ResponseEntity<String> welcomeCustomer(@PathVariable("id") String id) {
        if (id == null || id.isEmpty())
            throw new WelcomeMessageFiled("Please give the valid request");

        return new ResponseEntity<>("Welcome to the Customer Application", HttpStatus.OK);
    }

    @GetMapping(value = "/walmart/{great}")
    public ResponseEntity<?> getGreetMsgWalmart(@PathVariable("great") String great) {

        WalMartResponseStatus gretMsg = customerService.getGretMsg(great);
        return new ResponseEntity<>(gretMsg, HttpStatusCode.valueOf(gretMsg.getResponseCode()));

    }

    @GetMapping(value = "/getWalmartData")
    public ResponseEntity<?> getAllWalmartData() {
        WalMartResponseStatus<List<WalmartProperties>> listWalMartResponseStatus = customerService.walmartPropertiesList();
        return new ResponseEntity<>(listWalMartResponseStatus, HttpStatusCode.valueOf(listWalMartResponseStatus.getResponseCode()));
    }

}
