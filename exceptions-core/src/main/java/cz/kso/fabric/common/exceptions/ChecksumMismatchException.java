package cz.kso.fabric.common.exceptions;

import cz.kso.fabric.common.exceptions.annotations.HttpException;

@HttpException(status = 422)
public class ChecksumMismatchException extends FabricRuntimeException {
    public ChecksumMismatchException() {
        super("Content checksum does not match");
    }

    public ChecksumMismatchException(String format, Object... args) {
        super(format, args);
    }
}
