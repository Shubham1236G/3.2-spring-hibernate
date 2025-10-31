import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

// ---------- PART A: SPRING DEPENDENCY INJECTION (SIMULATION) ----------

// Simulate a Spring-style @Configuration
class Config {
    Course getCourse() {
        return new Course("Spring Framework Essentials");
    }

    Student getStudent() {
        return new Student("Rohan", getCourse());
    }
}

class Course {
    private String courseName;

    Course(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseName() {
        return courseName;
    }
}

class Student {
    private String name;
    private Course course;

    Student(String name, Course course) {
        this.name = name;
        this.course = course;
    }

    void display() {
        System.out.println("Student: " + name + " | Enrolled in: " + course.getCourseName());
    }
}

// ---------- PART B: HIBERNATE CRUD OPERATIONS (SIMULATION) ----------

class StudentEntity {
    int id;
    String name;
    int marks;

    StudentEntity(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | Marks: " + marks;
    }
}

class HibernateSimulator {
    private List<StudentEntity> students = new ArrayList<>();
    private AtomicInteger idGenerator = new AtomicInteger(100);

    void create(String name, int marks) {
        int id = idGenerator.incrementAndGet();
        students.add(new StudentEntity(id, name, marks));
        System.out.println("✅ Student Added: " + name + " (ID: " + id + ")");
    }

    void readAll() {
        System.out.println("\nAll Students:");
        students.forEach(System.out::println);
    }

    void update(int id, int newMarks) {
        for (StudentEntity s : students) {
            if (s.id == id) {
                s.marks = newMarks;
                System.out.println("✅ Updated Marks for " + s.name + " to " + newMarks);
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }

    void delete(int id) {
        students.removeIf(s -> s.id == id);
        System.out.println("✅ Deleted student with ID: " + id);
    }
}

// ---------- PART C: SPRING + HIBERNATE TRANSACTION MANAGEMENT (SIMULATION) ----------

class Account {
    int accNo;
    String holder;
    double balance;

    Account(int accNo, String holder, double balance) {
        this.accNo = accNo;
        this.holder = holder;
        this.balance = balance;
    }

    @Override
    public String toString() {
        return accNo + " | " + holder + " | ₹" + balance;
    }
}

class BankService {
    List<Account> accounts = new ArrayList<>();

    BankService() {
        accounts.add(new Account(101, "Rohan", 5000));
        accounts.add(new Account(102, "Neha", 7000));
    }

    void displayAccounts() {
        System.out.println("\nCurrent Account Balances:");
        accounts.forEach(System.out::println);
    }

    void transferMoney(int fromAcc, int toAcc, double amount) {
        Account sender = findAccount(fromAcc);
        Account receiver = findAccount(toAcc);

        if (sender == null || receiver == null) {
            System.out.println("❌ Invalid account details!");
            return;
        }

        if (sender.balance < amount) {
            System.out.println("❌ Insufficient balance! Transaction rolled back.");
            return;
        }

        try {
            // Simulate @Transactional atomic operation
            sender.balance -= amount;
            receiver.balance += amount;
            System.out.println("✅ Transaction Successful! ₹" + amount + " transferred from "
                    + sender.holder + " to " + receiver.holder);
        } catch (Exception e) {
            System.out.println("❌ Error occurred! Transaction rolled back.");
        }
    }

    private Account findAccount(int accNo) {
        return accounts.stream()
                .filter(a -> a.accNo == accNo)
                .findFirst()
                .orElse(null);
    }
}

// ---------- MAIN DRIVER PROGRAM ----------

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HibernateSimulator db = new HibernateSimulator();
        BankService bank = new BankService();
        Config springConfig = new Config();

        while (true) {
            System.out.println("\n====== SPRING + HIBERNATE APPLICATION SIMULATION ======");
            System.out.println("1. Dependency Injection (Spring Simulation)");
            System.out.println("2. Student CRUD (Hibernate Simulation)");
            System.out.println("3. Bank Transaction (Spring + Hibernate Simulation)");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("\n--- PART A: Dependency Injection ---");
                    Student student = springConfig.getStudent();
                    student.display();
                    break;

                case "2":
                    System.out.println("\n--- PART B: Hibernate CRUD ---");
                    System.out.println("1. Add Student");
                    System.out.println("2. View All");
                    System.out.println("3. Update Marks");
                    System.out.println("4. Delete Student");
                    System.out.print("Enter option: ");
                    String opt = sc.nextLine();

                    switch (opt) {
                        case "1":
                            System.out.print("Enter Name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter Marks: ");
                            int marks = sc.nextInt();
                            sc.nextLine();
                            db.create(name, marks);
                            break;
                        case "2":
                            db.readAll();
                            break;
                        case "3":
                            System.out.print("Enter Student ID: ");
                            int idU = sc.nextInt();
                            System.out.print("Enter New Marks: ");
                            int nm = sc.nextInt();
                            sc.nextLine();
                            db.update(idU, nm);
                            break;
                        case "4":
                            System.out.print("Enter Student ID to delete: ");
                            int idD = sc.nextInt();
                            sc.nextLine();
                            db.delete(idD);
                            break;
                        default:
                            System.out.println("Invalid option!");
                    }
                    break;

                case "3":
                    System.out.println("\n--- PART C: Transaction Management ---");
                    bank.displayAccounts();
                    System.out.print("From Account No: ");
                    int from = sc.nextInt();
                    System.out.print("To Account No: ");
                    int to = sc.nextInt();
                    System.out.print("Amount: ₹");
                    double amt = sc.nextDouble();
                    sc.nextLine();
                    bank.transferMoney(from, to, amt);
                    bank.displayAccounts();
                    break;

                case "4":
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
