package com.bookreviewhub.backend.domain.account.events.internal;

import com.bookreviewhub.backend.domain.account.events.base.DomainEvent;
import com.bookreviewhub.backend.domain.account.valueobjects.AccountId;
import lombok.Value;

import java.time.LocalDateTime;

@Value
public class AccountDeactivatedEvent implements DomainEvent {

    AccountId accountId;
    LocalDateTime occurredOn;

    @Override
    public LocalDateTime occurredOn() {
        return occurredOn;
    }
}
