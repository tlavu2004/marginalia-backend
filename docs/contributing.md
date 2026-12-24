# Contributing to Marginalia

Use `MRG` as the project key and keep task numbers distinct across the backend and frontend.

1. Start a task branch from an up-to-date `main`. Use a name such as `feat/mrg-12-book-catalog`, `fix/mrg-11-auth-build`, or `docs/mrg-10-blueprint`.
2. Use Conventional Commits with a scope on task branches. Examples include `feat(catalog): add paginated book listing`, `fix(auth): handle invalid credentials`, and `docs(readme): clarify local setup`. Sign commits with GPG.
3. Open a pull request targeting `main` and request review. Send changes to `main` through pull requests.
4. Use `[MRG-<number>] <Description>` for both the PR title and the squash commit title. Start the description with a capital letter. For example, use `[MRG-12] Add paginated book listing`.
5. After approval, squash merge and check that GitHub uses the agreed title.
## Backend checks

Run the Maven wrapper verify goal on Java 21 for code changes. When a change touches the schema, also verify the Flyway migrations on MySQL.
