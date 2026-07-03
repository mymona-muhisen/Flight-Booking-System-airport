import java.time.LocalDate;

public class Cancellation {
    private LocalDate cancellationDate;
    private double refundAmount;
    private Payment payment; // إضافة payment لربطها بالإلغاء

    public Cancellation(LocalDate cancellationDate, double refundAmount, Payment payment) {
        this.cancellationDate = cancellationDate;
        this.refundAmount = refundAmount;
        this.payment = payment;
    }

    public LocalDate getCancellationDate() {
        return cancellationDate;
    }

    public double getRefundAmount() {
        return refundAmount;
    }

    public Payment getPayment() {
        return payment; // getter ل payment
    }
}
