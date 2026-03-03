package fineManagement;
import java.time.LocalDate;
public class Payment {
    private int paymentId;
    private int studentId;
    private String fineType;
    private double amount;
    private LocalDate date;
    public Payment(int paymentId, int studentId, String fineType, double amount) {
        this.paymentId = paymentId;
        this.studentId = studentId;
        this.fineType = fineType;
        this.amount = amount;
        this.date = LocalDate.now();
    }
    public int getPaymentId() {
        return paymentId;
    }
    public int getStudentId() {
        return studentId;
    }
    public String getFineType() {
        return fineType;
    }
    public double getAmount() {
        return amount;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public void display() {
        System.out.println("paymentID : "+paymentId +" ,StudentId :"+ studentId +
                " ,FineType :" + fineType +
                " ,amount :" + amount +
                " ,Date : " + date);
    }
}
