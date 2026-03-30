package com.anirudh.Exceptions;


public class AiServiceUnavailableException extends RuntimeException{
    private static final String DEFAULT_MESSAGE =
            "AI service is currently unavailable or under maintenance. Please try again later.";

    public AiServiceUnavailableException(){
        super(DEFAULT_MESSAGE);
    }
    public AiServiceUnavailableException(Throwable cause){
        super(DEFAULT_MESSAGE, cause);
    }
}
