# Marginalia Architecture

Proposed for review. The existing backend still uses layered packages. Move code into feature packages as each feature is delivered.

| Module | Owns |
| --- | --- |
| Account | Account identity, role, status and persistence |
| Auth | Registration, login and the Spring Security integration |
| Catalog | Books, authors, genres, editions and public queries |
| Review | Review writes, ownership checks and rating aggregation |
| Shelf | Per-account reading status after MVP |

## Dependencies

Use a Spring Boot modular monolith backed by MySQL and Flyway. Controllers call feature application services. Services own transaction boundaries and use repositories for persistence. Request and response DTOs define HTTP contracts. Feature modules access other modules through their application interfaces where a cross-module operation is needed.

Auth uses account lookups and creation. Review uses account identity from the authenticated request and verifies book existence through Catalog. Catalog browse and search can run as ordinary SQL queries. Keep database constraints for relationships and review uniqueness.

## Simplification

Keep Spring Security, password encoding, Flyway, DTO validation and explicit account-state rules. Preserve the existing ULID database representation while verifying mapper and migration compatibility. Use a feature-specific identifier or a String where sufficient. Use Spring Data directly where the domain adds little beyond persistence and use java.time.Clock where deterministic time is needed.

Remove custom event publishing and the welcome email placeholder once coverage verifies registration still works. Defer a package-wide reorganization, dedicated search infrastructure and another identifier migration.
