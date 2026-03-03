package fineManagement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class PaymentService {
    private List<Payment> payments = new ArrayList<>();
    public void addPayment(Payment payment) {
        payments.add(payment);
        System.out.println("Payment Added Successfully!");
    }
    public void updatePayment(int paymentId,double newAmount) {
        for (Payment p : payments) {
            if (p.getPaymentId() == paymentId) {
                p.setAmount(newAmount);
                System.out.println("Payment Updated!");
                return;
            }
        }
        System.out.println("PaymentID Not Found!");
    }
    public void deletePayment(int paymentId) {
        payments.removeIf(p -> p.getPaymentId() == paymentId);
        System.out.println("Payment Deleted!");
    }
    public List<Payment> getAllPayments() {
        return payments;
    }
    public void filterByType(String type) {
        for (Payment p : payments) {
            if (p.getFineType().equalsIgnoreCase(type))
                p.display();
        }
    }
    public void filterByStudent(int studentId) {
        for (Payment p : payments) {
            if (p.getStudentId() == studentId)
                p.display();
        }
    }

    public void filterByDate(LocalDate date) {
        for (Payment p : payments) {
            if (p.getDate().equals(date))
                p.display();
        }
    }

    public void filterByTypeAndDateRange(String type,LocalDate start,LocalDate end) {
        for (Payment p : payments) {
            if (p.getFineType().equalsIgnoreCase(type) &&
                (p.getDate().isEqual(start) || p.getDate().isAfter(start)) &&
                (p.getDate().isEqual(end) || p.getDate().isBefore(end))) {
                p.display();
            }
        }
    }
}
