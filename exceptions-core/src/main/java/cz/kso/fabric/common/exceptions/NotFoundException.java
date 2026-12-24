package cz.kso.fabric.common.exceptions;

import cz.kso.fabric.common.exceptions.anotations.HttpException;

import java.util.UUID;

@HttpException(status = 404)
public class NotFoundException extends FabricRuntimeException {

    public NotFoundException(String resource, UUID id) {
        super("%s with ID %s not found", resource, id);
    }

    public NotFoundException(String format, Object... args) {
        super(format, args);
    }
}
