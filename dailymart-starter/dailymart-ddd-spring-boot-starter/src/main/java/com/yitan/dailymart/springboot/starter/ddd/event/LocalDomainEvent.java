/*
 * DailyMart
 */

package com.yitan.dailymart.springboot.starter.ddd.event;

import org.springframework.context.ApplicationEvent;

import java.io.Serial;
import java.time.Instant;
import java.util.UUID;

/**
 * 领域事件的基类
 * - 主要用于本地进程发送领域事件
 *
 * 包含事件ID、事件发生事件以及事件源，
 * 基类继承SpringBoot的ApplicationEvent类，这样在项目中可以方便使用SpringBoot的ApplicationEventPublisher来发布事件。
 */
public abstract class LocalDomainEvent<T> extends ApplicationEvent {

    @Serial
    private static final long serialVersionUID = 8057704899566664706L;

    private final String eventId;
    private final Instant occurredOn;
    private final T eventSource;

    public LocalDomainEvent(T eventSource) {
        super(eventSource);
        this.eventId = UUID.randomUUID().toString();
        this.occurredOn = Instant.now();
        this.eventSource = eventSource;
    }
}
