package com.payment_service.model;

import lombok.Data;

@Data
public class Failure implements Type{
    private final String msg;

    public Failure(String msg) {
        this.msg = msg;
    }
}
