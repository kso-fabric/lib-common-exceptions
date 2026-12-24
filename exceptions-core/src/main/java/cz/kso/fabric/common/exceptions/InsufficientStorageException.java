package cz.kso.fabric.common.exceptions;

import cz.kso.fabric.common.exceptions.annotations.HttpException;

@HttpException(status = 507)
public class InsufficientStorageException extends FabricRuntimeException {
    public InsufficientStorageException() {
        super("Insufficient storage");
    }

    public InsufficientStorageException(String format, Object... args) {
        super(format, args);
    }
}
