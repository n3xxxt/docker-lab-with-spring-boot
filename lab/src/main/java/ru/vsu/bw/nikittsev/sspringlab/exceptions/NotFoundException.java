package ru.vsu.bw.nikittsev.sspringlab.exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
