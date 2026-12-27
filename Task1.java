package workshop5;
interface PaymentMethod {
    void transferAmount(double amount);
}
class CreditCardPayment implements PaymentMethod {
    public void transferAmount(double amount) {
        System.out.println("Credit Card payment: " + amount);
    }
}

class EsewaPayment implements PaymentMethod {
    public void transferAmount(double amount) {
        System.out.println("eSewa payment: " + amount);
    }
}
class OrderService {

    private PaymentMethod payment;

    public OrderService(PaymentMethod payment) {
        this.payment = payment;
    }

    public void makePayment(double amount) {
        payment.transferAmount(amount);
    }
}
public class Task1 {
	 public static void main(String[] args) {

	        PaymentMethod payment = new EsewaPayment();

	        OrderService order = new OrderService(payment);

	        order.makePayment(1000);
	    }
}
