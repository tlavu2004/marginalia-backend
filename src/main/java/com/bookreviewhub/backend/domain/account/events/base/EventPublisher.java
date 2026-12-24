package com.bookreviewhub.backend.domain.account.events.base;

import java.util.Collection;

public interface EventPublisher {
    void publish(DomainEvent event);
    void publishAll(Collection<? extends DomainEvent> events);
}
