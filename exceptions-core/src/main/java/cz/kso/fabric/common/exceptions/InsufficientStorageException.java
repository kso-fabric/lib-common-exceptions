package cz.kso.fabric.common.exceptions;

public class InsufficientStorageException extends FabricRuntimeException {
    public InsufficientStorageException() {
        super("Insufficient storage");
    }

    public InsufficientStorageException(String format, Object... args) {
        super(format, args);
    }
}
