# Hello World Multi-Language Greeting Application

## Project Description
A Maven-based Java application that greets users in multiple languages with ASCII art rendering.

## Technologies Used
- Java 11
- Maven
- JFiglet (ASCII art rendering library)

## Supported Languages
- **Hungarian (hun)** - Default language
- **English (eng)**
- **Hindi (hin)**

## Build Instructions
```bash
mvn clean package
```

## Running the Application

### Basic Usage
```bash
java -jar target/hello-world.jar <name> [language]
```

### Examples
```bash
# Default to Hungarian
java -jar target/hello-world.jar Joe
# Output: Szia, Joe!

# Explicitly specify Hungarian
java -jar target/hello-world.jar Csaba hun
# Output: Szia, Csaba!

# English greeting
java -jar target/hello-world.jar Csaba eng
# Output: Hello, Csaba!

# Hindi greeting
java -jar target/hello-world.jar Csaba hin
# Output: Namaste, Csaba!

# Unknown language (error)
java -jar target/hello-world.jar Csaba xyz
# Output: Error: Unknown language 'xyz'
```

## Project Structure
```
homework nechee/
├── pom.xml
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── homework/
│                   └── HelloWorld.java
└── target/
    └── hello-world.jar (executable JAR)
```

## Features
- Multi-language support with at least 3 languages (Hungarian, English, Hindi)
- Default language is Hungarian when not specified
- Error handling for unknown languages
- ASCII art rendering of the user's name using ASCIIRender (JFiglet) library
- Executable JAR file with all dependencies included
