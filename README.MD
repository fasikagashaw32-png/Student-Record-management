# 🎓 Student Record Management System (Java Console Project)

## 📌 Project Description
This is a simple Student Record Management System built using Java.  
It demonstrates basic Object-Oriented Programming (OOP) concepts such as inheritance and polymorphism, along with file handling for saving and loading student data.

The system allows users to manage student records using a console-based menu.

---

## 🚀 Features

### 👨‍🎓 Student Management (CRUD)
- Add Student
- Search Student by ID
- Update Student Information
- Delete Student
- Display All Students

---

### 💾 File Handling
- Save student records to a text file (`students.txt`)
- Load student records automatically when the program starts
- Data is stored in CSV format (comma-separated values)

---

### 🧠 OOP Concepts Used
- **Inheritance**: Student class extends Person class
- **Polymorphism**:
  - Method Overriding (`show()` method)
  - Runtime behavior when displaying students

---

## 📂 Project Structure
-StudentSystem/

 -  Person.java 
- Student.java 
- Main.java 

---

## 💾 File Format

Data is stored in `students.txt` like this:
- 0040,fasika,software engineering,3.5

Each line represents:
ID, Name, Department, GPA

---

## ▶ How to Run

1. Compile all Java files:
   - javac *.java


2. Run the program:

   - java Main


3. Use the menu to:
- Add students
- Search students
- Update or delete students
- Save data to file

---

## 🧠 Learning Outcomes

- Understanding OOP (classes and objects)
- Using inheritance in Java
- Using polymorphism (method overriding)
- File handling with FileWriter and Scanner
- Working with arrays for data storage
- Building a console-based application

---

## ⚠ Notes

- Data is automatically loaded from file when program starts
- Always save data before exiting to avoid losing records
- Maximum storage is 100 students (array limit)

---

## 👨‍💻 Author
Fasika Gashaw
