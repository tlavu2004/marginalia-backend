package com.bookreviewhub.backend.domain.account.events.base;

import java.time.LocalDateTime;

// TODO: Add avatar update event at internal, integration and listeners levels

public interface DomainEvent {
    LocalDateTime occurredOn();
}
