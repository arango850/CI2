package com.example.beans;

import org.springframework.stereotype.Component;

@Component
public class BeanA {

    private String message;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    

}
