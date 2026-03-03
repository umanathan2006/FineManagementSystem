package fineManagement;
import java.util.List;
public class Student extends User {
    public Student(int id,String name,String email,String password) {
        super(id,name,email,password,"STUDENT");
    }
    public void viewTransactions(List<Payment> payments) {
        for (Payment p : payments) {
            if (p.getStudentId() ==this.userId) {
                p.display();
            }
        }
    }
}