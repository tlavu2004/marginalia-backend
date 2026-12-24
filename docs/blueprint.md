# Marginalia Blueprint

Marginalia is an open-source book catalog and review platform. The MVP lets a visitor find a book and read its reviews, then register and publish a rating and review.

## Delivery plan

| Order | Scope | Acceptance criteria |
| --- | --- | --- |
| 1 | Restore backend build and authentication | Maven verify succeeds on Java 21, Flyway runs on clean MySQL, and HTTP tests cover registration, duplicate credentials, login and access to an authenticated endpoint. |
| 2 | Publish a catalog | Visitors can browse and search seeded books by title, view book details, and paginate the results. Add catalog write APIs when the seed workflow becomes limiting. |
| 3 | Publish reviews | Signed-in users can submit a rating from 1 to 5, edit or delete their own review, and see book-level totals and average ratings. |
| 4 | Release the MVP | CI verifies the build and database migrations. A contributor can start the backend and frontend from documented setup steps. |
| 5 | Add a reading shelf | Readers can mark books as want to read, reading, or read. |

## Recovery order

1. Preserve the unfinished AccountId and UlidIdentifier changes while deciding whether the generic identifier should be removed. Maven currently stops on UlidIdentifier syntax errors.
2. Align AuthService and AccountService with the current Account factory, repository value objects and token service.
3. Re-run Maven compile, then verify Spring startup, Flyway and the authentication endpoints against MySQL. The current build has yet to reach the test phase.
4. Check whether V1 has been applied to persistent environments. If it has, preserve that migration and introduce schema changes in a forward migration.
5. Remove unused event infrastructure and the welcome email stub in a separate change once the authentication path is covered.

## Decisions for review

- Rate a book as a whole. Keep edition information optional and confirm the review constraint before changing the schema.
- Use one current review per account and book. Defer review history, votes, and recommendations.
- Defer the reading shelf, refresh tokens, and email notifications until the catalog and review flows work end to end.

See [Architecture](architecture.md) and [Contributing](contributing.md).
