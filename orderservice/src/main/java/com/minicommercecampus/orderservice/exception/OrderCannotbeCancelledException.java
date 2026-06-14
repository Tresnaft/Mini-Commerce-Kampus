package com.minicommercecampus.orderservice.exception;

public class OrderCannotbeCancelledException extends RuntimeException{
    public OrderCannotbeCancelledException(String msg){
        super(msg);
    }
}
