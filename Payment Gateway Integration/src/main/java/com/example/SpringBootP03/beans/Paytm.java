package com.example.SpringBootP03.beans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Paytm implements Partners{
    @Override
    public void payment(String amount) {
        System.out.println("Paytm Payment received for:- "+amount);
    }
}
