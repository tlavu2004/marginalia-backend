package com.bookreviewhub.backend.domain.account.events.base;

public interface EventHandler<T extends DomainEvent> {
    void handle(T event);
}
