import java.util.ArrayList;
import java.util.Scanner;

// ============ PERSON CLASS ============
class Person {
    int id;
    String name;

    Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

// ============ STUDENT CLASS ============
class Student extends Person {

    String department;
    ArrayList<Book> borrowedBooks = new ArrayList<Book>();

    Student(int id, String name, String department) {
        super(id, name);
        this.department = department;
    }

    void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    void displayDetails() {
        System.out.println("\nStudent ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Department: " + department);

        System.out.println("Borrowed Books:");

        if (borrowedBooks.size() == 0) {
            System.out.println("No books borrowed");
        } else {
            for (Book b : borrowedBooks) {
                System.out.println(b.bookName);
            }
        }
    }
}

// ============ LIBRARIAN CLASS ============
class Librarian extends Person {

    Librarian(int id, String name) {
        super(id, name);
    }

    void displayDetails() {
        System.out.println("Librarian ID: " + id);
        System.out.println("Librarian Name: " + name);
    }
}

// ============ BOOK CLASS ============
class Book {

    int bookId;
    String bookName;
    String authorName;
    boolean isAvailable;

    Book(int bookId, String bookName, String authorName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        isAvailable = true;
    }

    void displayBook() {
        System.out.println("\nBook ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author Name: " + authorName);

        if (isAvailable) {
            System.out.println("Status: Available");
        } else {
            System.out.println("Status: Issued");
        }
    }
}

// ============ INTERFACE ============
interface LibraryOperations {

    void issueBook(int studentId, int bookId);

    void returnBook(int studentId, int bookId);
}

// ============ LIBRARY CLASS ============
class Library implements LibraryOperations {

    ArrayList<Book> books = new ArrayList<Book>();
    ArrayList<Student> students = new ArrayList<Student>();

    // Add Book
    void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully");
    }

    // Add Student
    void addStudent(Student student) {
        students.add(student);
        System.out.println("Student Added Successfully");
    }

    // View Books
    void viewBooks() {

        if (books.size() == 0) {
            System.out.println("No Books Available");
        } else {
            for (Book b : books) {
                b.displayBook();
            }
        }
    }

    // Find Book
    Book findBook(int bookId) {

        for (Book b : books) {
            if (b.bookId == bookId) {
                return b;
            }
        }

        return null;
    }

    // Find Student
    Student findStudent(int studentId) {

        for (Student s : students) {
            if (s.id == studentId) {
                return s;
            }
        }

        return null;
    }

    // Issue Book
    public void issueBook(int studentId, int bookId) {

        Student s = findStudent(studentId);
        Book b = findBook(bookId);

        if (s == null) {
            System.out.println("Student Not Found");
            return;
        }

        if (b == null) {
            System.out.println("Book Not Found");
            return;
        }

        if (b.isAvailable == false) {
            System.out.println("Book Already Issued");
            return;
        }

        if (s.borrowedBooks.size() >= 3) {
            System.out.println("Student Cannot Borrow More Than 3 Books");
            return;
        }

        s.borrowBook(b);
        b.isAvailable = false;

        System.out.println("Book Issued Successfully");
    }

    // Return Book
    public void returnBook(int studentId, int bookId) {

        Student s = findStudent(studentId);
        Book b = findBook(bookId);

        if (s == null) {
            System.out.println("Student Not Found");
            return;
        }

        if (b == null) {
            System.out.println("Book Not Found");
            return;
        }

        if (s.borrowedBooks.contains(b) == false) {
            System.out.println("This Student Did Not Borrow This Book");
            return;
        }

        s.returnBook(b);
        b.isAvailable = true;

        System.out.println("Book Returned Successfully");
    }

    // View Student
    void viewStudent(int studentId) {

        Student s = findStudent(studentId);

        if (s == null) {
            System.out.println("Student Not Found");
        } else {
            s.displayDetails();
        }
    }
}

// ============ MAIN CLASS ============
public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        int choice;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Add Student");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. View Student Details");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID: ");
                    int bid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String bname = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String aname = sc.nextLine();

                    Book book = new Book(bid, bname, aname);

                    library.addBook(book);

                    break;

                case 2:

                    library.viewBooks();

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String sname = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    Student student = new Student(sid, sname, dept);

                    library.addStudent(student);

                    break;

                case 4:

                    System.out.print("Enter Student ID: ");
                    int stid = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int bkid = sc.nextInt();

                    library.issueBook(stid, bkid);

                    break;

                case 5:

                    System.out.print("Enter Student ID: ");
                    int rsid = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int rbid = sc.nextInt();

                    library.returnBook(rsid, rbid);

                    break;

                case 6:

                    System.out.print("Enter Student ID: ");
                    int vsid = sc.nextInt();

                    library.viewStudent(vsid);

                    break;

                case 7:

                    System.out.println("Program Ended");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 7);

        sc.close();
    }
}