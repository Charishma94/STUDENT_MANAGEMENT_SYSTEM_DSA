# Student Management System using Java (DSA Mini Project)

A beginner-friendly, menu-driven console application built in Java to manage student records. This project demonstrates the use of an `ArrayList`, Linear Search, Bubble Sort, traversal, and finding a maximum value.

## Features

- Add a student with ID, name, and marks
- View all student records
- Search for a student by ID
- Delete a student by ID
- Sort students by marks (highest to lowest) using Bubble Sort
- Find the topper
- Validate input and prevent duplicate student IDs

> **Note:** Records are stored in memory using an `ArrayList`. They are cleared when the program exits. File/database persistence is listed as a possible future enhancement.

## Data Structures and Algorithms

| Concept | Where it is used | Time complexity |
|---|---|---|
| `ArrayList<Student>` | Stores student records dynamically | Access by index: O(1); append: O(1) amortized |
| Linear Search | Finds a student by ID | O(n) |
| Traversal | Displays all students and checks for the topper | O(n) |
| Bubble Sort | Sorts students by marks in descending order | O(n²) worst/average; O(n) best with early-stop check |
| Delete by ID | Searches and removes a matching student | O(n) |

Here, `n` is the number of student records.

## Project Structure

```text
Student-Management-System-DSA/
├── src/
│   ├── Main.java
│   ├── Student.java
│   └── StudentManager.java
├── screenshots/
│   └── (add your own terminal screenshot here)
├── .gitignore
└── README.md
```

## Requirements

- Java Development Kit (JDK) 8 or later
- VS Code, IntelliJ IDEA, Eclipse, or any text editor/terminal

Check that Java is installed:

```bash
java -version
javac -version
```

## How to Compile and Run

Run these commands from the project root directory.

### Windows

```bash
javac -d out src\*.java
java -cp out Main
```

### macOS / Linux

```bash
javac -d out src/*.java
java -cp out Main
```

## Menu

```text
1. Add Student
2. View All Students
3. Search Student by ID
4. Delete Student by ID
5. Sort Students by Marks
6. Find Topper
7. Exit
```

## Suggested Manual Testing

| Test | Action | Expected result |
|---|---|---|
| Add valid record | Add ID 101, name Asha, marks 85 | Student added successfully |
| Duplicate ID | Add another student with ID 101 | Duplicate ID message |
| View records | Choose View All Students | All added records are displayed |
| Search existing ID | Search for 101 | Asha's record is displayed |
| Search missing ID | Search for 999 | Student not found |
| Delete existing ID | Delete 101 | Student deleted successfully |
| Sort records | Add marks 65, 92, 78 and sort | Records display 92, 78, 65 |
| Find topper | Choose Find Topper | Student with highest marks is displayed |
| Invalid marks | Enter -5 or 105 | Validation message |
| Empty list | Start program and view records | No student records found |

## Sample Run

```text
==================================
   STUDENT MANAGEMENT SYSTEM
==================================

------------- MENU -------------
1. Add Student
2. View All Students
3. Search Student by ID
4. Delete Student by ID
5. Sort Students by Marks
6. Find Topper
7. Exit
--------------------------------
Enter your choice: 1
Enter student ID: 101
Enter student name: Asha
Enter marks (0-100): 85
Student added successfully.

Enter your choice: 2
ID         NAME                 MARKS
------------------------------------------
101        Asha                 85.00
```

## GitHub Upload Instructions

1. Create a new GitHub repository named `Student-Management-System-DSA`.
2. Keep it **Public** if you want your faculty to view it using a link.
3. Upload the project folders and files, or use Git commands below.
4. Add a screenshot of your program running inside the `screenshots` folder.
5. Open the repository page and copy its URL to share with your faculty.

### Upload using Git

Run these commands from the project root after creating an empty GitHub repository:

```bash
git init
git add .
git commit -m "Add Student Management System Java DSA project"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/Student-Management-System-DSA.git
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username. Do not upload passwords, access tokens, or private information.

## Future Enhancements

- Save records permanently using file handling
- Connect the application to a database
- Add a graphical user interface
- Add sorting by name or student ID

## Author

Student DSA Mini Project
