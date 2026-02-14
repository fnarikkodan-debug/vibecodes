# VibeCodes Desktop Application

A modern Java desktop application built with JavaFX and Maven.

## Project Structure

```
vibecodes/
├── pom.xml                          # Maven configuration
├── README.md                        # Project documentation
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/vibecodes/app/
│   │   │       ├── MainApplication.java    # Main application entry point
│   │   │       ├── controller/              # UI controllers
│   │   │       │   └── MainController.java
│   │   │       ├── model/                  # Data models
│   │   │       ├── view/                   # Custom UI components
│   │   │       ├── util/                   # Utility classes
│   │   │       └── config/                 # Configuration classes
│   │   └── resources/
│   │       ├── fxml/                       # FXML view files
│   │       │   └── main-view.fxml
│   │       ├── css/                        # CSS stylesheets
│   │       │   └── styles.css
│   │       └── images/                     # Image assets
│   └── test/
│       └── java/
│           └── com/vibecodes/app/
│               ├── controller/              # Controller tests
│               ├── model/                  # Model tests
│               └── view/                   # View tests
```

## Prerequisites

- Java 17 or higher
- Maven 3.6.0 or higher
- JavaFX SDK (optional, Maven handles dependencies)

## Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd vibecodes
```

### 2. Build the Project

```bash
mvn clean compile
```

### 3. Run the Application

```bash
mvn javafx:run
```

### 4. Run Tests

```bash
mvn test
```

### 5. Package the Application

```bash
mvn clean package
```

The executable JAR will be created in the `target/` directory.

## Development

### Adding New Features

1. **Controllers**: Add new controllers in `src/main/java/com/vibecodes/app/controller/`
2. **Views**: Create FXML files in `src/main/resources/fxml/`
3. **Models**: Define data models in `src/main/java/com/vibecodes/app/model/`
4. **Styles**: Add CSS styles in `src/main/resources/css/`

### Best Practices

- Follow Java naming conventions
- Use FXML for UI layout separation
- Implement proper logging with SLF4J
- Write unit tests for new functionality
- Keep controllers thin and business logic in services

## Technology Stack

- **Java 17**: Modern Java features and performance
- **JavaFX 21**: Rich desktop application framework
- **Maven**: Dependency management and build automation
- **SLF4J + Logback**: Logging framework
- **JUnit 5**: Unit testing framework
- **TestFX**: JavaFX testing support

## IDE Setup

### IntelliJ IDEA

1. Open the project as a Maven project
2. Ensure Java 17 is set as the project SDK
3. Enable annotation processing if needed

### Eclipse

1. Import as an existing Maven project
2. Set Java 17 as the compiler compliance level
3. Update Maven project configuration

### VS Code

1. Install the Extension Pack for Java
2. Open the project folder
3. VS Code will detect the Maven project automatically

## Common Commands

```bash
# Clean and compile
mvn clean compile

# Run the application
mvn javafx:run

# Run tests
mvn test

# Package application
mvn clean package

# Generate dependency tree
mvn dependency:tree

# Check for updates
mvn versions:display-dependency-updates
```

## Troubleshooting

### JavaFX Runtime Issues

If you encounter JavaFX runtime errors, ensure:

1. Java 17+ is installed and configured
2. Maven dependencies are properly resolved
3. The `javafx-maven-plugin` is correctly configured

### Build Issues

For build-related problems:

1. Run `mvn clean` to remove old artifacts
2. Check your Maven version (`mvn --version`)
3. Verify internet connectivity for dependency downloads

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Run the test suite
6. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.
