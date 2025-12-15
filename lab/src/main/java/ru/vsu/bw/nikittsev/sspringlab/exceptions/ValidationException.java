package ru.vsu.bw.nikittsev.sspringlab.exceptions;

public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}
