# Assignment 3 – Git Fundamentals and Collaboration

## Student Record Management System

A Java-based student record management application developed to demonstrate Git fundamentals, version control, branching, merging, conflict resolution and remote repository collaboration.

## Objectives

- Initialize and maintain an independent Git repository.
- Implement functionality using feature branches.
- Merge feature branches into the main branch.
- Create and manually resolve deliberate merge conflicts.
- Configure a Java/Maven .gitignore file.
- Demonstrate remote push and pull operations.

## Application Features

- Store student ID, name and marks.
- Maintain ten student records using ArrayList.
- Display all student records.
- Display the total number of students.
- Search students by ID using Java Streams.
- Handle missing student records using Optional.
- Display appropriate search results.

## Technologies Used

- Java 21
- Java Collections Framework
- Stream API
- Optional
- Git
- GitHub
- Visual Studio Code
- Windows PowerShell

## Branching Strategy

| Branch | Purpose |
|---|---|
| main | Stable application version |
| feature/student-search | Student search functionality |
| feature/title-update-a | First application title modification |
| feature/title-update-b | Second application title modification |

## Merge Conflict

A deliberate merge conflict was created by modifying the same application title in two separate branches.

The conflict was manually resolved by selecting the combined title STUDENT RECORD MANAGEMENT SYSTEM.

Detailed documentation is available in MERGE-CONFLICT.md.

## Compile and Run

Compilation:

`javac Student.java StudentRecordApp.java`

Execution:

`java StudentRecordApp`

## Test Results

| Test Case | Result |
|---|---|
| Display ten student records | PASS |
| Search student ID 105 | PASS |
| Search student ID 999 | PASS |
| Display resolved application title | PASS |
| Application execution after merge | PASS |

## Learning Outcomes

- Git repository initialization.
- Git staging and commit operations.
- Feature branch development.
- Explicit merge commits.
- Merge conflict identification and resolution.
- Java/Maven ignore configuration.
- Remote repository collaboration.

## Project Structure

- Student.java – Student model class.
- StudentRecordApp.java – Main application.
- README.md – Project documentation.
- MERGE-CONFLICT.md – Conflict resolution documentation.
- commit-history.txt – Git commit history.
- .gitignore – Java/Maven ignore configuration.
- evidence/ – Execution and Git workflow screenshots.

## Remote Collaboration Demonstration

This section was added directly through GitHub
to demonstrate retrieving remote repository
changes using the git pull command.
