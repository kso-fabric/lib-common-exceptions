package cz.kso.fabric.common.exceptions;

import cz.kso.fabric.common.exceptions.annotations.HttpException;

@HttpException(status = 400)
public class BadRequestException extends FabricRuntimeException {

    public BadRequestException() {
        super();
    }

    public BadRequestException(String format, Object... args) {
        super(format, args);
    }
}
