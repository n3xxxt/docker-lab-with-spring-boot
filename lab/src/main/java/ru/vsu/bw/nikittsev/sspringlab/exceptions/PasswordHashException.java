package ru.vsu.bw.nikittsev.sspringlab.exceptions;


public class PasswordHashException extends RuntimeException {
    public PasswordHashException(String message) {
        super(message);
    }
}
