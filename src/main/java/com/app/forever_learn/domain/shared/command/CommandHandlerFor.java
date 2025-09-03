package com.app.forever_learn.domain.shared.command;

import org.springframework.stereotype.Component;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Component
public @interface CommandHandlerFor {
    Class<?> value();
}