package com.revature.spring.ioc;

public class MessageService {
    private String message;

    public MessageService() {
        this.message = "Default Message";
    }

    public MessageService(String message) {
        this.message = message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
