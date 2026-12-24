package com.bookreviewhub.backend.domain.account.events.internal;

import com.bookreviewhub.backend.domain.account.events.base.DomainEvent;
import com.bookreviewhub.backend.domain.account.valueobjects.AccountId;
import lombok.Value;

import java.time.LocalDateTime;

@Value
public class AccountBannedEvent implements DomainEvent {

    AccountId accountId;
    AccountId actorId;
    String reason;
    LocalDateTime occurredOn = LocalDateTime.now();

    @Override
    public LocalDateTime occurredOn() {
        return occurredOn;
    }
}
