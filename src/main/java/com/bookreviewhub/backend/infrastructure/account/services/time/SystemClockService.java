package com.bookreviewhub.backend.infrastructure.account.services.time;

import com.bookreviewhub.backend.domain.account.services.ports.ClockService;

import java.time.Clock;
import java.time.Instant;

public class SystemClockService implements ClockService {

    private final Clock clock;

    public SystemClockService(Clock clock) {
        this.clock = clock;
    }

    @Override
    public Instant now() {
        return Instant.now(clock);
    }
}
