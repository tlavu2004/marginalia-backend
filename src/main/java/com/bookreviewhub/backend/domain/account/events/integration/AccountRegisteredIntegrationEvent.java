package com.bookreviewhub.backend.domain.account.events.integration;

import com.bookreviewhub.backend.domain.account.events.base.DomainEvent;
import lombok.Value;

import java.time.LocalDateTime;

@Value
public class AccountRegisteredIntegrationEvent implements DomainEvent {

    String accountId;
    String email;
    LocalDateTime occurredOn = LocalDateTime.now();

    @Override
    public LocalDateTime occurredOn() {
        return occurredOn;
    }
}
