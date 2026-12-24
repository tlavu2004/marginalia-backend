# Marginalia Backend

Marginalia is a book discovery and review project. This repository contains the Spring Boot API, account model, and MySQL migrations. The browser app lives in [marginalia-frontend](https://github.com/tlavu2004/marginalia-frontend).

## Project status

Registration and login are the first milestone. Their controllers exist, and the auth integration and build are being restored. The schema includes books, editions, genres, and reviews. Catalog and review APIs are planned.

| Area | Stack |
| --- | --- |
| Runtime and build | Java 21, Spring Boot 3.5.5, Maven Wrapper |
| Persistence | MySQL, Spring Data JPA, Flyway |
| Authentication | Spring Security, password hashing, JWT |

## Local setup

Install Java 21 and have a MySQL instance available. Create an empty development database and a database user with permission to apply migrations.

```powershell
git clone https://github.com/tlavu2004/marginalia-backend.git
Set-Location marginalia-backend
Copy-Item .env.example .env
```

Fill in the local values in [`.env.example`](.env.example) through your `.env` copy.

| Settings | Purpose |
| --- | --- |
| `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USERNAME`, `DB_PASSWORD` | MySQL connection |
| `DB_SSL_MODE`, `DB_SERVER_TIMEZONE` | Connection options for your database |
| `APP_JWT_SECRET`, `APP_JWT_EXPIRATION` | Token signing secret and lifetime |
| `ALLOWED_ORIGINS` | Frontend origin, for example `http://localhost:5173` |
| `CLOUDINARY_*` | Avatar configuration declared by the current application |

Use local credentials and keep `.env` out of Git. Start the backend from the repository root.

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=dev"
```

The backend defaults to `http://localhost:8080`. The `dev` profile enables Flyway and reads migrations from [`src/main/resources/db/migration`](src/main/resources/db/migration). Use `./mvnw` in a POSIX shell.

## API overview

| Method | Path | Intended behavior |
| --- | --- | --- |
| POST | `/api/auth/register` | Create an account |
| POST | `/api/auth/login` | Return an access token after successful authentication |

The frontend reads the login token from `data.accessToken`. Protected requests use `Authorization: Bearer <access-token>`.

## Development

Run `.\mvnw.cmd clean verify` to build and test the backend. Use this command to check the current branch while auth recovery is in progress.

The Java sources are grouped into presentation, application, domain, infrastructure, and shared packages. See the [blueprint](docs/blueprint.md), [architecture](docs/architecture.md), and [contributing guide](docs/contributing.md) for the proposed direction and PR workflow.

## Roadmap

| Stage | Planned work |
| --- | --- |
| Authentication | Restore registration and login, validate access tokens on protected requests, and verify the flow with the frontend. |
| Book catalog | List and view books, search by title, filter by genre or author, and paginate results. Evaluate book submissions and editing permissions. |
| Reviews and ratings | Read and publish reviews, give star ratings, and edit or delete your own review. Evaluate review history separately. |
| Reading shelf | Bookmark books and track reading status. |

### Ideas under evaluation

- Review voting, abuse reports, images in reviews, and review approval.
- Moderator tools to list, edit, and remove books or reviews.
- Admin account listing and details, role changes, and banning or unbanning accounts.
- Admin dashboard with book and member counts. Email confirmation at registration and full-text search across books and authors.

See the [blueprint](docs/blueprint.md) for milestone details and acceptance criteria.
