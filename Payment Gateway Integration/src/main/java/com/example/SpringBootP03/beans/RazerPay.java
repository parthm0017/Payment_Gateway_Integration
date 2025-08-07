package com.example.SpringBootP03.beans;

import org.springframework.stereotype.Component;

@Component
public class RazerPay implements Partners{
    @Override
    public void payment(String amount) {
        System.out.println("RazerPay Payment received for:- "+amount);
    }
}
