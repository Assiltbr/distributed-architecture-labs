package com.example.soap.ws;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import com.example.soap.ws.stub.*;

@SpringBootApplication
@RestController
public class SpringBootSoapWsClient1Application {
    @Autowired
    private SoapClient client;

    @PostMapping("/getLoanStatus")
    public Acknowledgement getLoanStatus(@RequestBody CustomerRequest request) {
        return client.getLoanStatus(request);
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringBootSoapWsClient1Application.class, args);
    }
}