import java.io.*;
import java.util.*;

public class StudentManagement {

    
    static class Student {
        private int rollNo;
        private String name;
        private String email;
        private String course;
        private double marks;

        public Student(int rollNo, String name, String email, String course, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.email = email;
            this.course = course;
            this.marks = marks;
        }

        public int getRollNo() { return rollNo; }
        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getCourse() { return course; }
        public double getMarks() { return marks; }

        public String toCSV() {
            return rollNo + "," + name + "," + email + "," + course + "," + marks;
        }

        public static Student fromCSV(String line) {
            String[] p = line.split(",", -1);
            if (p.length < 5) return null;
            try {
                return new Student(Integer.parseInt(p[0].trim()), p[1].trim(),
                        p[2].trim(), p[3].trim(), Double.parseDouble(p[4].trim()));
            } catch (Exception e) {
                return null;
            }
        }

        public String toString() {
            return "Roll No: " + rollNo + "\nName: " + name + "\nEmail: " + email +
                   "\nCourse: " + course + "\nMarks: " + marks + "\n";
        }
    }


    static class FileUtil {
        private String fileName;

        public FileUtil(String fileName) {
            this.fileName = fileName;
        }

        public List<Student> readStudents() {
            List<Student> list = new ArrayList<>();
            File file = new File(fileName);
            if (!file.exists()) {
                try { file.createNewFile(); } catch (IOException e) {}
                return list;
            }

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    Student s = Student.fromCSV(line);
                    if (s != null) list.add(s);
                }
            } catch (IOException e) {
                System.out.println("Error reading file: " + e.getMessage());
            }
            return list;
        }

        public void writeStudents(List<Student> students) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, false))) {
                for (Student s : students) {
                    bw.write(s.toCSV());
                    bw.newLine();
                }
            } catch (IOException e) {
                System.out.println("Error writing to file: " + e.getMessage());
            }
        }

        public Student readLastRecordRandomAccess() {
            try (RandomAccessFile raf = new RandomAccessFile(fileName, "r")) {
                long length = raf.length();
                if (length == 0) return null;

                long pointer = length - 1;
                while (pointer >= 0) {
                    raf.seek(pointer);
                    if (raf.readByte() == '\n' && pointer != length - 1) break;
                    pointer--;
                }

                if (pointer < 0) raf.seek(0);
                else raf.seek(pointer + 1);

                String lastLine = raf.readLine();
                return Student.fromCSV(lastLine);
            } catch (IOException e) {
                System.out.println("RandomAccessFile error: " + e.getMessage());
                return null;
            }
        }
    }

    
    static class StudentManager {
        private List<Student> students;
        private FileUtil fileUtil;

        public StudentManager(String fileName) {
            fileUtil = new FileUtil(fileName);
            students = fileUtil.readStudents();
        }

        public void addStudent(Student s) { students.add(s); }

        public void displayAll() {
            if (students.isEmpty()) System.out.println("No students found.");
            else for (Student s : students) System.out.println(s);
        }

        public void searchByName(String name) {
            boolean found = false;
            for (Student s : students) {
                if (s.getName().equalsIgnoreCase(name) ||
                    s.getName().toLowerCase().contains(name.toLowerCase())) {
                    System.out.println(s);
                    found = true;
                }
            }
            if (!found) System.out.println("No student found with that name.");
        }

        public void deleteByName(String name) {
            Iterator<Student> it = students.iterator();
            boolean deleted = false;
            while (it.hasNext()) {
                if (it.next().getName().equalsIgnoreCase(name)) {
                    it.remove();
                    deleted = true;
                }
            }
            if (deleted) System.out.println("Deleted successfully.");
            else System.out.println("No record found to delete.");
        }

        public void sortByMarksDesc() {
            students.sort((a, b) -> Double.compare(b.getMarks(), a.getMarks()));
            System.out.println("Sorted by marks (Descending).");
        }

        public void sortByNameAsc() {
            students.sort(Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER));
            System.out.println("Sorted by name (Ascending).");
        }

        public void save() { fileUtil.writeStudents(students); }

        public void showLastRecord() {
            Student s = fileUtil.readLastRecordRandomAccess();
            if (s == null) System.out.println("No record found.");
            else {
                System.out.println("Last Record (using RandomAccessFile):");
                System.out.println(s);
            }
        }
    }

    
    public static void main(String[] args) {
        final String FILE_NAME = "students.txt";
        StudentManager manager = new StudentManager(FILE_NAME);
        Scanner sc = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println("\n===== STUDENT MANAGEMENT MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search by Name");
            System.out.println("4. Delete by Name");
            System.out.println("5. Sort by Marks (Descending)");
            System.out.println("6. Sort by Name (Ascending)");
            System.out.println("7. Read Last Record (RandomAccessFile)");
            System.out.println("8. Save and Exit");
            System.out.print("Enter choice: ");
            String ch = sc.nextLine();

            switch (ch) {
                case "1":
                    try {
                        System.out.print("Enter Roll No: ");
                        int roll = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();
                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();
                        System.out.print("Enter Marks: ");
                        double marks = Double.parseDouble(sc.nextLine());
                        manager.addStudent(new Student(roll, name, email, course, marks));
                        System.out.println("Student added successfully!");
                    } catch (Exception e) {
                        System.out.println("Invalid input, please try again.");
                    }
                    break;
                case "2": manager.displayAll(); break;
                case "3":
                    System.out.print("Enter name to search: ");
                    manager.searchByName(sc.nextLine());
                    break;
                case "4":
                    System.out.print("Enter name to delete: ");
                    manager.deleteByName(sc.nextLine());
                    break;
                case "5": manager.sortByMarksDesc(); manager.displayAll(); break;
                case "6": manager.sortByNameAsc(); manager.displayAll(); break;
                case "7": manager.showLastRecord(); break;
                case "8":
                    manager.save();
                    System.out.println("Data saved. Exiting...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
        sc.close();
    }
}
 
    

