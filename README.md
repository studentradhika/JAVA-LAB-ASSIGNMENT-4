# JAVA-LAB-ASSIGNMENT-4
# Student Management System (Java)

This project is a **console-based Student Management System** written in Java.  
It uses **File Handling, OOP, Collections, RandomAccessFile, BufferedReader/Writer**  
to manage student records stored in a text file (`students.txt`).

---

## 📌 Features

### ✔ 1. Add Student  
- Enter Roll No, Name, Email, Course, Marks  
- Stored temporarily in ArrayList  
- Saved to file on exit

### ✔ 2. View All Students  
Displays all saved students in a readable format.

### ✔ 3. Search Student by Name  
- Case-insensitive search  
- Partial search supported  
- Prints matching student details

### ✔ 4. Delete Student by Name  
- Deletes matching records  
- Uses Iterator (safe deletion)

### ✔ 5. Sort by Marks (Descending)  
- Highest marks → Lowest marks

### ✔ 6. Sort by Name (Ascending A–Z)  
Uses Java Comparator with case-insensitive sorting.

### ✔ 7. Read Last Record (RandomAccessFile)  
- Efficiently fetches **last line** without reading whole file  
- Useful for quick access

### ✔ 8. Save & Exit  
- Saves all student records to `students.txt`  
- Exits the program safely

---


Records are stored as CSV:


