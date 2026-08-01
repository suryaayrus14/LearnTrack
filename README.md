# LearnTrack

## Project Description

LearnTrack is a console-based Student and Course Management System developed using Core Java.

The application allows administrators to:

- Manage Students
- Manage Courses
- Manage Enrollments

This project is designed to strengthen Core Java concepts, including:

- Variables, data types, and control flow
- Classes, objects, and constructors
- Static and instance members
- Object-Oriented Programming (Encapsulation, Inheritance, and Polymorphism)
- Collections using ArrayList
- Custom exception handling
- Clean code and modular project structure

The project intentionally focuses on Java fundamentals without advanced topics such as concurrency, streams, or design patterns.

---

## How to Compile and Run

### Using IntelliJ IDEA (Recommended)

1. Open the project in IntelliJ IDEA.
2. Open `Main.java` located in:

   `src/com/airtribe/learntrack/ui/Main.java`

3. Click **Run** to compile and execute the application.

### Using Command Prompt

1. Navigate to the project's `src` folder.

2. Compile the project:

```bash
javac com/airtribe/learntrack/**/*.java
```

3. Run the application:

```bash
java com.airtribe.learntrack.ui.Main
```

---

## Project Structure

```
LearnTrack/
│
├── src/
│   └── com.airtribe.learntrack/
│       ├── entity/
│       ├── enums/
│       ├── exception/
│       ├── service/
│       ├── ui/
│       └── util/
│
├── docs/
│
├── README.md
└── .gitignore
```
## Class Diagram

The following UML class diagram illustrates the relationships between the main classes used in the LearnTrack application.

[LearnTrack Class Diagram](docs/class-diagram.png)

### Package Description

- **entity** – Domain classes such as Student, Course, Enrollment, Person, and Trainer.
- **service** – Business logic for managing students, courses, and enrollments.
- **exception** – Custom exception classes.
- **enums** – Enumeration classes used throughout the project.
- **ui** – Console-based user interface containing the Main class.
- **util** – Utility classes used across the application.
- **docs** – Project documentation and design notes.

---

## Features

- Add, update, search, and deactivate students
- Add, update, search, and deactivate courses
- Enroll students in courses
- Update enrollment status
- View all students, courses, and enrollments
- Custom exception handling
- Modular package structure

---

## Usage

1. Run the application.
2. Choose an option from the main menu.
3. Follow the prompts displayed on the console.
4. Enter `0` or choose the Exit option to terminate the application.