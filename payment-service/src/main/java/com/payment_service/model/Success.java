package com.payment_service.model;

import lombok.Data;

@Data
public class Success implements Type{
    private final String msg;
    public Success(String msg) {
        this.msg = msg;
    }
}
