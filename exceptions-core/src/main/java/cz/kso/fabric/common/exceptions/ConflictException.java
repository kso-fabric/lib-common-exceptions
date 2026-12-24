package cz.kso.fabric.common.exceptions;

public class ConflictException extends FabricRuntimeException {

    public ConflictException(String message) {
        super(message);
    }

    public ConflictException(String format, Object... args) {
        super(format, args);
    }
}
