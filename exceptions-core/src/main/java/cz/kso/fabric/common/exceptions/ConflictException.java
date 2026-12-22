package cz.kso.fabric.common.exceptions;

public class ConflictException extends RuntimeException {

    public ConflictException(String message) {
        super(message);
    }

    public ConflictException(String format, Object... args) {
        super(String.format(format, args));
    }
}
