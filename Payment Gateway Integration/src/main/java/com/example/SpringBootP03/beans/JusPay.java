package com.example.SpringBootP03.beans;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Lazy
public class JusPay implements Partners{
    @Override
    public void payment(String amount) {
        System.out.println("JusPay Payment received for:- "+amount);
    }
}
