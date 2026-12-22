package cz.kso.fabric.common.exceptions;

public class BadRequestException extends RuntimeException {

    public BadRequestException() {
        super();
    }

    public BadRequestException(String format, Object... args) {
        super(String.format(format, args));
    }
}
