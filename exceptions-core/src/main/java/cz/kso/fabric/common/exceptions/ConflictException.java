package cz.kso.fabric.common.exceptions;

import cz.kso.fabric.common.exceptions.annotations.HttpException;

@HttpException(status = 409)
public class ConflictException extends FabricRuntimeException {

    public ConflictException(String message) {
        super(message);
    }

    public ConflictException(String format, Object... args) {
        super(format, args);
    }
}
