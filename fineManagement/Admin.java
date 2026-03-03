package fineManagement;
import java.util.List;
public class Admin extends User {
    public Admin(int id,String name,String email,String password) {
        super(id,name,email,password,"ADMIN");
    }
    public void viewAllPayments(List<Payment> payments) {
        for (Payment p : payments) {
            p.display();
        }
    }
}