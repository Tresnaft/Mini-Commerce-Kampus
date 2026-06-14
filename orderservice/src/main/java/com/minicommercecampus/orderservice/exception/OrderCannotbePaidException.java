package com.minicommercecampus.orderservice.exception;

public class OrderCannotbePaidException extends RuntimeException{
    public OrderCannotbePaidException(String msg){
        super(msg);
    }
}
