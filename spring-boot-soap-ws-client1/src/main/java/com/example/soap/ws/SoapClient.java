package com.example.soap.ws;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;
import com.example.soap.ws.stub.*;

@Service
public class SoapClient {
    @Autowired
    private Jaxb2Marshaller marshaller;

    public Acknowledgement getLoanStatus(CustomerRequest request) {
        WebServiceTemplate template = new WebServiceTemplate(marshaller);
        return (Acknowledgement) template.marshalSendAndReceive("http://localhost:8082/ws", request);
    }
}