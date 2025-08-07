package com.example.SpringBootP03.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Flipkart {

    @Autowired
    @Qualifier("jusPay")
    Partners part;

    @Value("${jdbc.url}")
    public String url;

    public void paymentGateway(String amount){
        System.out.println(url);
        part.payment(amount);
    }
}
