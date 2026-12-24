package cz.kso.fabric.common.exceptions;

import cz.kso.fabric.common.exceptions.annotations.HttpException;

@HttpException(status = 415)
public class UnsupportedMediaTypeException extends FabricRuntimeException {

    public UnsupportedMediaTypeException(String contentType) {
        super("Unsupported media type: %s", contentType);
    }

    public UnsupportedMediaTypeException(String format, Object... args) {
        super(format, args);
    }
}
