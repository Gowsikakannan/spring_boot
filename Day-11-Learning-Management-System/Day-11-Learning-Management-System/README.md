# Day-11: Learning Management System (Java LLD)

## Features
- Register students with unique IDs and valid email addresses.
- View sample courses and instructors.
- Enroll a student in a course; duplicate enrollment is prevented.
- Complete lessons one by one.
- Track course completion progress.
- View registered students.

## Classes
- `User`: common user details.
- `Student`: student details and enrolled course IDs.
- `Instructor`: instructor details.
- `Course`: course information and lessons.
- `Enrollment`: student-course enrollment and progress.
- `LearningManagementSystem`: application operations.
- `Main`: console menu.

## Run (Java 17 or later)
Open a terminal in the `src` folder:

```powershell
javac *.java
java Main
```

## Note
This is a learning project with sample courses and in-memory data. Student registrations and progress reset when the application exits. No database is connected.
