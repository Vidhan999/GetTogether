package com.example.hangout.exception;


public class CustomException extends Exception {
    public CustomException(String msg) {
        this.msg = msg;
    }

    String msg;




}
