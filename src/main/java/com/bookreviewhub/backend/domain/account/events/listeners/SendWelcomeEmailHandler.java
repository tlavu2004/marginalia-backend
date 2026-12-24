package com.bookreviewhub.backend.domain.account.events.listeners;

import com.bookreviewhub.backend.application.account.service.AccountService;
import com.bookreviewhub.backend.domain.account.events.base.EventHandler;
import com.bookreviewhub.backend.domain.account.events.internal.AccountRegisteredEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SendWelcomeEmailHandler implements EventHandler<AccountRegisteredEvent> {

    // TODO: Integrate with an actual email service
    @Override
    public void handle(AccountRegisteredEvent event) {
        System.out.printf(
                "[DomainEvent] Account registered: %s — Simulating welcome email to %s%n",
                event.getAccountId(),
                event.getEmail().value()
        );
    }
}
