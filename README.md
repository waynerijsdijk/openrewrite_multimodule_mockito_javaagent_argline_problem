# openrewrite-multi-module-argLine-AddMockitoJavaAgentToMavenSurefirePlugin

This is a multi-module Maven project configured for Java 25. It is designed to demonstrate and test how OpenRewrite's recipes execute in a multi-module context, particularly:
- `org.openrewrite.java.migrate.UpgradeToJava25` (upgrades the project to Java 25)
- `org.openrewrite.java.migrate.AddMockitoJavaAgentToMavenSurefirePlugin` (adds Mockito Java agent arguments to the `maven-surefire-plugin` configuration's `<argLine>`)

## Structure
- **Root POM**: Manages the dependency versions, compiler parameters, and plugins.
- **`submodule-a`**: Submodule inheriting from parent and utilizing Mockito.
- **`submodule-b`**: Submodule inheriting from parent and utilizing Mockito.

## Building and Testing the Project
To compile the project and execute all JUnit 5 tests, run:
```bash
mvn clean test
```

## Running OpenRewrite Recipes
To execute the active recipes (already configured inside the parent `pom.xml` under `<activeRecipes>`):
```bash
mvn rewrite:run
```

To dry-run and see what changes would be made without committing any modifications to your source files:
```bash
mvn rewrite:dryRun
```
