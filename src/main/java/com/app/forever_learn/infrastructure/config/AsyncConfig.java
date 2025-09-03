package com.app.forever_learn.infrastructure.config;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

@Configuration
@EnableAsync
@Slf4j
public class AsyncConfig {
    public static final String MAIL_TASK_EXECUTOR = "mailTaskExecutor";

    @Bean(name = MAIL_TASK_EXECUTOR)
    public Executor mailTaskExecutor() {
        var executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(2);
        executor.setMaxPoolSize(5);
        executor.setQueueCapacity(100);
        executor.setThreadNamePrefix("MailAsync-");
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());

        executor.setTaskDecorator(task -> {
            final Map<String, String> contextMap = MDC.getCopyOfContextMap();
            final String taskId = UUID.randomUUID().toString();

            return () -> {
                long startTime = System.currentTimeMillis();
                Map<String, String> newContextMap = contextMap != null ? new HashMap<>(contextMap) : new HashMap<>();

                // Thêm thông tin về task async
                newContextMap.put("asyncTaskId", taskId);
                newContextMap.put("asyncTaskType", "MAIL");
                newContextMap.put("asyncStartTime", String.valueOf(startTime));

                try {
                    MDC.setContextMap(newContextMap);

                    // Log thông tin bắt đầu
                    log.info("Async mail task started: taskId={}, thread={}",
                            taskId, Thread.currentThread().getName());

                    // Thực thi task
                    task.run();
                } catch (Exception e) {
                    // Log lỗi nếu có
                    log.error("Async mail task failed: taskId={}, thread={}, error={}",
                            taskId, Thread.currentThread().getName(), e.getMessage(), e);
                    throw e;
                } finally {
                    // Log thông tin kết thúc
                    long duration = System.currentTimeMillis() - startTime;
                    log.info("Async mail task completed: taskId={}, thread={}, duration={}ms",
                            taskId, Thread.currentThread().getName(), duration);

                    // Xóa context để tránh rò rỉ
                    MDC.clear();
                }
            };
        });

        executor.initialize();
        return executor;
    }
}
