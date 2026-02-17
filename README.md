# CLI Notes Manager

> A robust, industry-standard Java application for managing personal notes via the command line, featuring persistent file storage and a scalable architecture.


## Overview
The **CLI Notes Manager** is a pure Java application designed to demonstrate mastery of core computer science concepts including **File I/O**, **Exception Handling**, and **Object-Oriented Design**.

Unlike typical student projects, this application implements a **Layered Architecture** (Model-Service-Controller), ensuring separation of concerns and maintainability. It features an in-memory caching system to minimize disk I/O operations, syncing data only upon startup and shutdown.

## ✨ Key Features
* **CRUD Operations:** Create, Read, Update, and Delete notes seamlessly.
* **Data Persistence:** Automatically saves data to a local text file (`notes_db.txt`) using `BufferedWriter`.
* **Performance Optimization:** Uses an **In-Memory Cache** (ArrayList) for runtime operations to reduce latency.
* **Robust Error Handling:** Custom checked exceptions (`NoteAppException`) and input sanitization prevent crashes.
* **Input Validation:** "Crash-proof" user input handling using `Scanner` utility wrappers.

## Architecture
The project follows a modular **Service-Layer Pattern**:

* **`com.notesapp.model`**: Defines the `Note` entity (POJO).
* **`com.notesapp.service`**: Interface-based logic for loose coupling (`NoteService`).
* **`com.notesapp.service.impl`**: Implementation handling File I/O logic.
* **`com.notesapp.exception`**: Custom checked exceptions for business logic errors.
* **`com.notesapp.util`**: Static utilities for safe user input.

##  How to Run
1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/your-username/cli-notes-manager.git](https://github.com/your-username/cli-notes-manager.git)
    ```
2.  **Compile the Java files:**
    ```bash
    javac -d bin src/com/notesapp/*.java src/com/notesapp/**/*.java
    ```
3.  **Run the application:**
    ```bash
    java -cp bin com.notesapp.Main
    ```

##  Project Structure

src/
└── com/
└── notesapp/
├── Main.java               # Entry Point
├── model/
│   └── Note.java           # Data Model
├── service/
│   ├── NoteService.java    # Interface
│   └── impl/
│       └── FileNoteServiceImpl.java
├── exception/
│   └── NoteAppException.java
└── util/
└── InputUtil.java      # Input Helper