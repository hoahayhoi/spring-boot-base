package com.app.forever_learn.domain.shared.command;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.aop.support.AopUtils;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Slf4j
public class AnnotationCommandBus implements CommandBus {

    private final ApplicationContext applicationContext;
    private final Map<Class<?>, CommandHandler<?, ?>> handlers = new ConcurrentHashMap<>();

    public AnnotationCommandBus(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    @PostConstruct
    public void initialize() {
        Map<String, Object> handlerBeans = applicationContext.getBeansWithAnnotation(CommandHandlerFor.class);

        log.info("Found {} @CommandHandlerFor annotated beans", handlerBeans.size());

        handlerBeans.forEach((name, bean) -> {
            if (bean instanceof CommandHandler<?, ?> handler) {

                Class<?> handlerClass = handler.getClass();
                if (AopUtils.isAopProxy(handler)) {
                    handlerClass = AopUtils.getTargetClass(handler);
                }
                Class<?> commandType = handlerClass
                        .getAnnotation(CommandHandlerFor.class).value();

                log.info("Registering handler {} for command type {}",
                        handler.getClass().getName(), commandType.getName());

                handlers.put(commandType, handler);
            } else {
                log.warn("Bean '{}' is annotated with @CommandHandlerFor but does not implement QueryHandler interface", name);
            }
        });
    }

    @Override
    @SuppressWarnings("unchecked")
    public <C, R> R dispatch(C command) {
        Class<?> commandClass = command.getClass();

        CommandHandler<C, R> handler = (CommandHandler<C, R>) handlers.get(commandClass);

        if (handler == null) {
            log.error("No handler found for query: {}", commandClass.getName());
            throw new IllegalArgumentException("No handler found for query: " + commandClass.getName());
        }

        return handler.handle(command);
    }
}
