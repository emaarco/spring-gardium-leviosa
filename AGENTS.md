# AGENTS.md

Runnable Kotlin and Spring Boot examples, one Gradle module per blog post. Each module has a README that explains it.

- **Verify gate:** `./gradlew build` with JDK 25; it includes ktlint. For one module: `./gradlew :examples:<module>:build`. `./gradlew ktlintFormat` fixes the formatting.
- **Keep the examples independent.** `architecture-combined` holds its own copies of the rules in `archunit` and `konsist` on purpose, so that readers can take a single module. Apply a rule change to every copy it concerns.
- **The architecture rules live in `src/main`**, although their classes end in `Test`: the GraphQL examples extend them in their own tests.
- **API changes** in an example with a `bruno/` folder need the same change in its Bruno requests; CI runs them against the started app.
- **The README is part of the example.** Readers come from the blog post, so update it together with the code.
