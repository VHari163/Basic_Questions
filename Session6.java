
import java.util.*;

class Book {

    private int bookId;
    private String bookName;
    private String author;
    private boolean issued;

    // Constructor
    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.issued = false;
    }

    // Issue book
    void issueBook() {

        if (!issued) {
            issued = true;
            System.out.println("Book Issued Successfully");
        }
        else {
            System.out.println("Book Already Issued");
        }
    }

    // Return book
    void returnBook() {

        if (issued) {
            issued = false;
            System.out.println("Book Returned Successfully");
        }
        else {
            System.out.println("Book Was Not Issued");
        }
    }

    // Display book details
    void displayBook() {

        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Status: " + (issued ? "Issued" : "Available"));
    }
}


class Student {

    private int studentId;
    private String studentName;
    private String department;

    // Constructor
    Student(int studentId, String studentName, String department) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
    }

    // Getter
    int getStudentId() {
        return studentId;
    }

    // Setter
    void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    void setDepartment(String department) {
        this.department = department;
    }

    // Display student details
    void displayStudent() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Department: " + department);
        System.out.println("----------------------");
    }
}


public class Session6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SECTION 6: STRINGS, OOPS AND COLLECTIONS =====");
        System.out.println("1. Email Validator");
        System.out.println("2. Library Management Using OOPS");
        System.out.println("3. Student Record Management Using Collections");

        System.out.print("\nEnter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {


            // Q1. Email Validator
            case 1: {

                System.out.print("Enter email address: ");
                String email = sc.next();

                int at = email.indexOf('@');
                int dot = email.lastIndexOf('.');

                if (email.contains(" ")) {
                    System.out.println("Invalid Email: Spaces Not Allowed");
                }
                else if (at <= 0) {
                    System.out.println("Invalid Email: Missing or Incorrect @");
                }
                else if (dot <= at + 1 || dot == email.length() - 1) {
                    System.out.println("Invalid Email: Incorrect Domain or Extension");
                }
                else if (email.indexOf('@', at + 1) != -1) {
                    System.out.println("Invalid Email: Multiple @ Symbols");
                }
                else if (dot - at <= 1) {
                    System.out.println("Invalid Email");
                }
                else {
                    System.out.println("Valid Email Address");
                }

                break;
            }


            // Q2. Library Management Using OOPS
            case 2: {

                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Book Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Author Name: ");
                String author = sc.nextLine();

                Book book = new Book(id, name, author);

                int bookChoice;

                do {

                    System.out.println("\n===== LIBRARY MENU =====");
                    System.out.println("1. Display Book");
                    System.out.println("2. Issue Book");
                    System.out.println("3. Return Book");
                    System.out.println("4. Exit");

                    System.out.print("Enter choice: ");
                    bookChoice = sc.nextInt();

                    switch (bookChoice) {

                        case 1:
                            book.displayBook();
                            break;

                        case 2:
                            book.issueBook();
                            break;

                        case 3:
                            book.returnBook();
                            break;

                        case 4:
                            System.out.println("Exiting Library Menu");
                            break;

                        default:
                            System.out.println("Invalid Choice");
                    }

                } while (bookChoice != 4);

                break;
            }


            // Q3. Student Record Management Using Collections
            case 3: {

                ArrayList<Student> students = new ArrayList<>();

                HashMap<Integer, Student> studentMap = new HashMap<>();

                int studentChoice;

                do {

                    System.out.println("\n===== STUDENT MANAGEMENT MENU =====");
                    System.out.println("1. Add Student");
                    System.out.println("2. Search Student");
                    System.out.println("3. Update Student");
                    System.out.println("4. Delete Student");
                    System.out.println("5. Display All Students");
                    System.out.println("6. Exit");

                    System.out.print("Enter choice: ");
                    studentChoice = sc.nextInt();

                    switch (studentChoice) {

                        // Add student
                        case 1: {

                            System.out.print("Enter Student ID: ");
                            int id = sc.nextInt();

                            if (studentMap.containsKey(id)) {
                                System.out.println("Student ID Already Exists");
                                break;
                            }

                            sc.nextLine();

                            System.out.print("Enter Student Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Department: ");
                            String department = sc.nextLine();

                            Student s = new Student(id, name, department);

                            students.add(s);
                            studentMap.put(id, s);

                            System.out.println("Student Added Successfully");

                            break;
                        }


                        // Search student
                        case 2: {

                            System.out.print("Enter Student ID: ");
                            int id = sc.nextInt();

                            if (studentMap.containsKey(id)) {

                                studentMap.get(id).displayStudent();

                            }
                            else {
                                System.out.println("Student Not Found");
                            }

                            break;
                        }


                        // Update student
                        case 3: {

                            System.out.print("Enter Student ID: ");
                            int id = sc.nextInt();

                            if (studentMap.containsKey(id)) {

                                sc.nextLine();

                                System.out.print("Enter New Name: ");
                                String name = sc.nextLine();

                                System.out.print("Enter New Department: ");
                                String department = sc.nextLine();

                                Student s = studentMap.get(id);

                                s.setStudentName(name);
                                s.setDepartment(department);

                                System.out.println("Student Updated Successfully");

                            }
                            else {
                                System.out.println("Student Not Found");
                            }

                            break;
                        }


                        // Delete student
                        case 4: {

                            System.out.print("Enter Student ID: ");
                            int id = sc.nextInt();

                            if (studentMap.containsKey(id)) {

                                Student s = studentMap.remove(id);
                                students.remove(s);

                                System.out.println("Student Deleted Successfully");

                            }
                            else {
                                System.out.println("Student Not Found");
                            }

                            break;
                        }


                        // Display all students
                        case 5: {

                            if (students.isEmpty()) {
                                System.out.println("No Student Records Found");
                            }
                            else {

                                for (Student s : students) {
                                    s.displayStudent();
                                }
                            }

                            break;
                        }


                        case 6:
                            System.out.println("Exiting Student Management");
                            break;


                        default:
                            System.out.println("Invalid Choice");
                    }

                } while (studentChoice != 6);

                break;
            }


            default:
                System.out.println("Invalid Choice");

        }

        sc.close();
    }
}
