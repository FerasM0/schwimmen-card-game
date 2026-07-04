# Schwimmen Card Game

A legacy university project written in Kotlin/JVM using Gradle.

This application implements the card game **Schwimmen** with a graphical user interface based on the BGW GUI framework. The project was originally developed as part of a university software project and is kept here for documentation and portfolio purposes.


## Features

- Graphical card game application
- Support for 2 to 4 players
- Game logic for the card game Schwimmen
- Separate entity, service, and view layers
- Unit tests with JUnit 5
- Gradle-based build automation
- Code coverage reports with JaCoCo
- Static code analysis with Detekt
- HTML documentation generation with Dokka

## Tech Stack

- Kotlin/JVM
- Gradle
- JUnit 5
- JaCoCo
- Detekt
- Dokka
- BGW GUI Framework

## Requirements

- JDK 11
- Internet connection for the first Gradle build, because Gradle downloads the required dependencies automatically

## Project Structure

```text
src/main/kotlin      Application source code
src/main/resources   Images and application resources
src/test/kotlin      Unit tests
src/test/resources   Test resources
build.gradle.kts     Gradle build configuration
settings.gradle.kts  Gradle project settings
gradle/wrapper       Gradle Wrapper files
```

The main entry point of the application is:

```text
src/main/kotlin/Main.kt
```

## Getting Started

Clone the repository:

```bash
git clone <repository-url>
cd <repository-folder>
```

On macOS or Linux, make sure the Gradle Wrapper is executable:

```bash
chmod +x gradlew
```

Run the application:

```bash
./gradlew run
```

On Windows:

```powershell
.\gradlew.bat run
```

## Running Tests

Run all unit tests:

```bash
./gradlew test
```

On Windows:

```powershell
.\gradlew.bat test
```

After running the tests, the HTML test report is generated in:

```text
public/test/index.html
```

## Code Coverage

Code coverage is generated with JaCoCo.

Run:

```bash
./gradlew test
```

The coverage report is generated automatically after the tests and can be found here:

```text
public/coverage/index.html
```

## Static Code Analysis

Run Detekt to analyze the Kotlin code:

```bash
./gradlew detekt
```

The Detekt report is generated in:

```text
public/detekt/
```

## Documentation

Generate HTML documentation with Dokka:

```bash
./gradlew dokkaHtml
```

The generated documentation can be found here:

```text
public/dokka/index.html
```

## Build Artifacts

Create a JAR file:

```bash
./gradlew jar
```

Create a distribution ZIP:

```bash
./gradlew distZip
```

The distribution ZIP is generated as:

```text
public/distribution.zip
```

## Useful Gradle Commands

```bash
./gradlew run        # Start the application
./gradlew test       # Run tests and generate test/coverage reports
./gradlew build      # Compile, test, and build the project
./gradlew jar        # Create a JAR file
./gradlew distZip    # Create a distribution ZIP
./gradlew detekt     # Run static code analysis
./gradlew dokkaHtml  # Generate documentation
./gradlew clean      # Remove generated build files and reports
```

## Repository Notes

The following folders are generated locally and should not be committed to Git:

```text
build/
.gradle/
.idea/
public/
```

They can be regenerated at any time using the Gradle commands above.

## Status

Archived / legacy university project.

This repository is mainly intended to document the project structure, technologies used, and development workflow. It is not actively maintained as a production application.
