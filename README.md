# Maven Java CLI App

This project provides a basic command-line application built with Maven and Java 21. It demonstrates a standard project structure, enforces Java and Maven versions, and includes basic logging and testing setup.

## Table of Contents

- [Prerequisites](#prerequisites)
- [Project Structure and Conventions](#project-structure-and-conventions)
- [Build the Project](#build-the-project)
- [Run Tests](#run-tests)
- [Package the Application](#package-the-application)
- [Execute the JAR](#execute-the-jar)
- [Customization](#customization)
  - [Change GroupId, ArtifactId, and Package](#change-groupid-artifactid-and-package)
  - [Add a Dependency](#add-a-dependency)
- [License](#license)

## Prerequisites

To build and run this project, you need to have the following installed on your system:

*   **Java Development Kit (JDK) 21 or higher**: The project is configured to compile and run with Java 21.
*   **Apache Maven 3.9 or higher**: Maven is used for building, testing, and packaging the application.

Please ensure that `java` and `mvn` commands are accessible from your terminal.

## Project Structure and Conventions

The project follows standard Maven and Java conventions:

```
.
├── .editorconfig          # Editor configuration for consistent coding style
├── .gitignore             # Specifies intentionally untracked files to ignore
├── LICENSE                # Project license placeholder
├── pom.xml                # Maven Project Object Model file
├── README.md              # This README file
└── src                    # Source code root
    ├── main               # Main application sources
    │   └── java           # Java source files
    │       └── org        # Base package directory
    │           └── example
    │               └── app
    │                   ├── App.java        # Main entry point of the application
    │                   ├── AppConfig.java  # Application configuration (Java Record)
    │                   └── AppUtils.java   # Simple utility class
    └── test               # Test sources
        └── java           # Java test files
            └── org
                └── example
                    └── app
                        └── AppTest.java    # JUnit 5 tests for the application
```

*   **Package Naming**: The base package for source code is `org.example.app`.
*   **Configuration**: `.editorconfig` ensures consistent formatting (UTF-8, 2 spaces indentation, LF line endings, final newline).
*   **Version Enforcement**: `pom.xml` uses `maven-enforcer-plugin` to ensure Java 21+ and Maven 3.9+ are used.

## Build the Project

To compile the source code, run the following Maven command:

```bash
mvn compile
```

This will download all necessary dependencies and compile the Java source files into `.class` files in the `target/classes` directory.

## Run Tests

To execute the unit tests, use the following Maven command:

```bash
mvn test
```

This will run all tests defined in `src/test/java` using JUnit 5 via the `maven-surefire-plugin`.

To run a full verification including compilation and tests:

```bash
mvn clean verify
```

## Package the Application

To package the application into an executable JAR file, use the following command:

```bash
mvn package
```

This will compile the code, run tests, and then create a `maven-java-cli-app-1.0.0-SNAPSHOT.jar` file in the `target/` directory. This JAR includes all necessary dependencies for execution.

## Execute the JAR

Once the JAR is packaged, you can run the application from the command line:

```bash
java -jar target/maven-java-cli-app-1.0.0-SNAPSHOT.jar
```

You can also pass arguments to the application:

```bash
java -jar target/maven-java-cli-app-1.0.0-SNAPSHOT.jar "Hello World"
```

The application will log messages to the console using SLF4J (with `slf4j-simple` for runtime output).

## Customization

### Change GroupId, ArtifactId, and Package

To change the project's identifying coordinates and package structure:

1.  **Modify `pom.xml`**: Update the `<groupId>`, `<artifactId>`, and `<version>` elements.
    ```xml
    <groupId>com.yourcompany</groupId>
    <artifactId>your-new-app-name</artifactId>
    <version>1.0.0</version>
    ```
2.  **Rename Package Directories**:
    *   Rename the directory `src/main/java/org/example/app` to reflect your new package, e.g., `src/main/java/com/yourcompany/yournewapp`.
    *   Do the same for `src/test/java/org/example/app`.
3.  **Update Package Declarations**: In all Java files (`.java`), change the `package org.example.app;` declaration to your new package, e.g., `package com.yourcompany.yournewapp;`.
4.  **Update `Main-Class` in `pom.xml`**: If you changed the package of your `App.java` file, update the `mainClass` entry in the `maven-jar-plugin` configuration:
    ```xml
    <mainClass>com.yourcompany.yournewapp.App</mainClass>
    ```

### Add a Dependency

To add a new dependency to your project, edit the `pom.xml` file and add a new `<dependency>` block within the `<dependencies>` section.

For example, to add Apache Commons Lang:

```xml
<dependencies>
    <!-- Existing dependencies -->

    <dependency>
        <groupId>org.apache.commons</groupId>
        <artifactId>commons-lang3</artifactId>
        <version>3.13.0</version> <!-- Use the latest stable version -->
    </dependency>
</dependencies>
```

After adding a dependency, run `mvn compile` or `mvn package` to download it.

## License

The content of the `LICENSE` file is a placeholder. It states:

```
To be completed by the project owner.
```

The project owner should replace this with an appropriate open-source license.
