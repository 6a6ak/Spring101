# Spring101

This is a simple Spring Boot demo project for learning and experimenting with Java Spring Boot applications.

## Features
- REST API endpoints for greeting in different languages
- Main application class: `Spring101Application`
- Example controller: `Hello_World`

## Endpoints
- `/` : Returns a styled HTML greeting
- `/sv` : Returns a greeting in Swedish
- `/en` : Returns a greeting in English

## Getting Started

### Prerequisites
- Java JDK 17 or newer (tested with JDK 24)
- Gradle (included via `gradlew` wrapper)

### Build and Run

1. **Build the project:**
   ```powershell
   .\gradlew.bat clean build
   ```
2. **Run the application:**
   ```powershell
   .\gradlew.bat bootRun
   ```
3. **Access the endpoints:**
   Open your browser and go to `http://localhost:8080/`

## Project Structure
```
Spring101/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── Spring101Application.java
│   │   │   └── Hello_World.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/example/demo/
│           └── Spring101ApplicationTests.java
├── build.gradle
├── gradlew
├── gradlew.bat
└── README.md
```

## License
This project is for educational purposes.
