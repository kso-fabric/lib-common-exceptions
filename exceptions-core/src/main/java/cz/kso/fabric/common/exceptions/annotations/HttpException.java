package cz.kso.fabric.common.exceptions.annotations;

import java.lang.annotation.*;

@Inherited
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface HttpException {
    int status() default 500;
}
