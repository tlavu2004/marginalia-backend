package com.bookreviewhub.backend.domain.account.events.internal;

import com.bookreviewhub.backend.domain.account.enums.Role;
import com.bookreviewhub.backend.domain.account.events.base.DomainEvent;
import com.bookreviewhub.backend.domain.account.valueobjects.AccountId;
import lombok.Value;

import java.time.LocalDateTime;

@Value
public class AccountRoleChangedEvent implements DomainEvent {

    AccountId accountId;
    Role oldRole;
    Role newRole;
    LocalDateTime occurredOn;

    @Override
    public java.time.LocalDateTime occurredOn() {
        return occurredOn;
    }
}
