package io.marutsuki.api.exceptions;

public class MarutsukiException extends RuntimeException {
    public MarutsukiException(String message, Throwable e) {
        super(message, e);
    }
    public MarutsukiException(String message) {
        super(message);
    }
}
