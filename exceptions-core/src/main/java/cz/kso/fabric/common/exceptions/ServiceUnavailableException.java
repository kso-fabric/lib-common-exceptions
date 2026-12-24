package cz.kso.fabric.common.exceptions;

public class ServiceUnavailableException extends FabricRuntimeException {
    public ServiceUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
