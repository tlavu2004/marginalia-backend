package com.bookreviewhub.backend.infrastructure.account.services.id;

import com.bookreviewhub.backend.domain.account.services.ports.UniqueIdGenerator;
import de.huxhorn.sulky.ulid.ULID;

import java.rmi.server.UID;

public class ULIDGenerator implements UniqueIdGenerator {

    private final ULID ulid = new ULID();

    @Override
    public String generateUniqueId() {
        return ulid.nextULID();
    }
}
