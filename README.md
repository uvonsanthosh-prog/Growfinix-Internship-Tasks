# CLI Real Estate Property Manager

A Java 21 command-line application for managing real-estate listings.

## Requirements
- JDK 21
- (Optional) Maven 3.9+

## Run on Windows
Open Command Prompt or PowerShell in this project folder:

```powershell
javac -version
java -version
mvn clean package
java -jar target/real-estate-property-manager-1.0.0.jar
```

If you do not have Maven, compile and run directly:

```powershell
mkdir out
javac -d out src\main\java\com\internship\realestate\*.java
java -cp out com.internship.realestate.Main
```

## Features
- Add, list, find, update, and delete properties
- Filter by city and inclusive price range
- Sort by price (ascending or descending)
- Display listing statistics
- Uses a Java record for immutable property data
- Uses `ArrayList`, `Comparator`, and the Streams API

## Design
- `Property`: immutable data carrier implemented as a Java record
- `PropertyType`: supported property categories
- `PropertyManager`: collection operations and business logic
- `Main`: interactive CLI and input validation

The application starts with a few sample listings so that filtering and sorting can be tested immediately. Data is held in memory and resets when the application exits; persistent storage was not part of the supplied task description.
