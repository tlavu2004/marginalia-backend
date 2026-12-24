package com.bookreviewhub.backend.domain.account.events.internal;

import com.bookreviewhub.backend.domain.account.events.base.DomainEvent;
import com.bookreviewhub.backend.domain.account.valueobjects.AccountId;
import com.bookreviewhub.backend.domain.account.valueobjects.Email;
import lombok.Value;

import java.time.LocalDateTime;

@Value
public class AccountRegisteredEvent implements DomainEvent {

    AccountId accountId;
    Email email;
    LocalDateTime occurredOn = LocalDateTime.now();

    @Override
    public LocalDateTime occurredOn() {
        return occurredOn;
    }
}
