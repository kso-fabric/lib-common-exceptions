package cz.kso.fabric.common.exceptions;

public class BadRequestException extends FabricRuntimeException {

    public BadRequestException() {
        super();
    }

    public BadRequestException(String format, Object... args) {
        super(format, args);
    }
}
