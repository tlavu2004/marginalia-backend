package com.bookreviewhub.backend.domain.account.services.ports;

import java.time.Instant;

public interface ClockService {

    Instant now();
}
