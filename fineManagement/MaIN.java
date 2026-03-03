package fineManagement;
import java.time.LocalDate;
import java.util.*;
public class MaIN{
    static Scanner sc = new Scanner(System.in);
    static List<User> users = new ArrayList<>();
    static PaymentService paymentService = new PaymentService();
    public static void main(String[] args) {
        users.add(new Admin(1, "Admin", "admin@gmail.com", "123"));
        users.add(new Cashier(2, "Cashier", "cash@gmail.com", "123"));
        users.add(new Student(3, "Umanathan", "umanathanm2gmail.com", "123"));
        while (true) {
            System.out.println("\n===== STUDENT FINE MANAGEMENT SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    loginUser();
                    break;
                case 3:
                    System.exit(0);
            }
        }
    }
    public static void registerUser() {
        System.out.println("Enter Name:");
        String name = sc.next();
        System.out.println("Enter Email:");
        String email = sc.next();
        System.out.println("Enter Password:");
        String password = sc.next();
        System.out.println("Select Role: 1.Admin 2.Cashier 3.Student");
        int roleChoice = sc.nextInt();
        int id = users.size() + 1;
        if (roleChoice == 1)
            users.add(new Admin(id, name, email, password));
        else if (roleChoice == 2)
            users.add(new Cashier(id, name, email, password));
        else
            users.add(new Student(id, name, email, password));
        System.out.println("User Registered Successfully!");
    }
    public static void loginUser() {
        System.out.println("Enter Email:");
        String email = sc.next();
        System.out.println("Enter Password:");
        String password = sc.next();
        for (User user : users) {
            if (user.login(email, password)) {
                System.out.println("Login Successful!");
                if (user instanceof Admin)
                    adminMenu((Admin) user);
                else if (user instanceof Cashier)
                    cashierMenu((Cashier) user);
                else
                    studentMenu((Student) user);
                return;
            }
        }
        System.out.println("Invalid Credentials!");
    }
    public static void adminMenu(Admin admin) {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. View All Payments");
            System.out.println("2. Add Payment");
            System.out.println("3. Update Payment");
            System.out.println("4. Delete Payment");
            System.out.println("5. Filter By Fine Type");
            System.out.println("6. Filter By Student");
            System.out.println("7. Filter By Date");
            System.out.println("8. Filter By Type Within Date Range");
            System.out.println("9. Logout");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    admin.viewAllPayments(paymentService.getAllPayments());
                    break;
                case 2:
                    addPayment();
                    break;
                case 3:
                    System.out.println("Enter Payment ID:");
                    int uid = sc.nextInt();
                    System.out.println("Enter New Amount:");
                    double newAmount = sc.nextDouble();
                    paymentService.updatePayment(uid, newAmount);
                    break;
                case 4:
                    System.out.println("Enter Payment ID:");
                    int did = sc.nextInt();
                    paymentService.deletePayment(did);
                    break;
                case 5:
                    System.out.println("Enter Fine Type:");
                    paymentService.filterByType(sc.next());
                    break;
                case 6:
                    System.out.println("Enter Student ID:");
                    paymentService.filterByStudent(sc.nextInt());
                    break;
                case 7:
                    System.out.println("Enter Date (YYYY-MM-DD):");
                    LocalDate date = LocalDate.parse(sc.next());
                    paymentService.filterByDate(date);
                    break;
                case 8:
                    System.out.println("Enter Fine Type:");
                    String type = sc.next();
                    System.out.println("Enter Start Date (YYYY-MM-DD):");
                    LocalDate start = LocalDate.parse(sc.next());
                    System.out.println("Enter End Date (YYYY-MM-DD):");
                    LocalDate end = LocalDate.parse(sc.next());
                    paymentService.filterByTypeAndDateRange(type, start, end);
                    break;
                case 9:
                    return;
            }
        }
    }
    public static void cashierMenu(Cashier cashier) {
        while (true) {
            System.out.println("\n--- CASHIER MENU ---");
            System.out.println("1. Add Payment");
            System.out.println("2. Update Payment");
            System.out.println("3. Delete Payment");
            System.out.println("4. Logout");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    addPayment();
                    break;
                case 2:
                    System.out.println("Enter Payment ID:");
                    int uid = sc.nextInt();
                    System.out.println("Enter New Amount:");
                    double newAmount = sc.nextDouble();
                    paymentService.updatePayment(uid, newAmount);
                    break;
                case 3:
                    System.out.println("Enter Payment ID:");
                    int did = sc.nextInt();
                    paymentService.deletePayment(did);
                    break;
                case 4:
                    return;
            }
        }
    }
    public static void studentMenu(Student student) {
        while (true) {
            System.out.println("\n--- STUDENT MENU ---");
            System.out.println("1. View Profile");
            System.out.println("2. Edit Profile");
            System.out.println("3. Logout");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    student.viewProfile();
                    break;
                case 2:
                    System.out.println("Enter New Name:");
                    student.name = sc.next();
                    System.out.println("Enter your new Email :");
                    student.email = sc.next();
                    System.out.println("Enter your new Password");
                    student.password = sc.next();
                    System.out.println("Profile Updated!");
                    break;
                case 3:
                    return;
            }
        }
    }
    public static void addPayment() {
        System.out.println("Enter Payment ID:");
        int pid = sc.nextInt();
        System.out.println("Enter Student ID:");
        int sid = sc.nextInt();
        System.out.println("Enter Fine Type:");
        String type = sc.next();
        System.out.println("Enter Amount:");
        double amount = sc.nextDouble();
        Payment payment = new Payment(pid,sid,type,amount);
        paymentService.addPayment(payment);
    }
}
