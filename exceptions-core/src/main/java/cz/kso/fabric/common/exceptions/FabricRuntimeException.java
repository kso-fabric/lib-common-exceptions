package cz.kso.fabric.common.exceptions;

public abstract class FabricRuntimeException extends RuntimeException {

    public FabricRuntimeException() {
        super();
    }

    public FabricRuntimeException(String msg) {
        super(msg);
    }

    public FabricRuntimeException(String format, Object... args) {
        super(String.format(format, args));
    }

    public FabricRuntimeException(Throwable cause, String format, Object... args) {
        super(String.format(format, args), cause);
    }

    public FabricRuntimeException(String msg, Throwable cause) {
        super(msg, cause);
    }

    public FabricRuntimeException(Throwable cause) {
        super(cause);
    }
}
