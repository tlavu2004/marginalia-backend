# Contributing to Marginalia

Use MRG as the project key. Track task numbers in pull requests until a dedicated tracker is introduced.

1. Branch from main for each task. For example, use feat/mrg-3-catalog or fix/mrg-4-registration.
2. Use Conventional Commits on the branch, for example feat(catalog): add paginated book listing.
3. Open a pull request for review. Keep main updated through reviewed pull requests and use squash merge.
4. Set the squash commit title to the task key and a sentence-case summary, for example [MRG-3] Add paginated book listing.
5. Run the Maven wrapper verify goal on Java 21 before merging backend changes. Include MySQL migration verification when a change touches the schema.

MRG-1 covers the account foundation squash. MRG-2 covers the blueprint, architecture and workflow review.
