package cz.kso.fabric.common.exceptions;

public class ChecksumMismatchException extends FabricRuntimeException {
    public ChecksumMismatchException() {
        super("Content checksum does not match");
    }

    public ChecksumMismatchException(String format, Object... args) {
        super(format, args);
    }
}
