package com.sidalifetoumi.tasks.exceptions;

/*
    @Author Fetoumi Sidali
    @Created 12/7/2025
*/
public class TaskNotFoundException extends RuntimeException{
    public TaskNotFoundException(String message) {
        super(message);
    }
}
