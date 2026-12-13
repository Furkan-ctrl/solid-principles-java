class DiscountService{
    public double applyDiscount(double amount) {
        if (amount > 1000) {
            return amount * 0.9;
        }
        return amount;
    }
}

interface PaymentMethod {
    void pay(double amount);
}

interface RefundablePayment extends PaymentMethod { // because if we have refund we already have pay()
    void refund(double amount);
}

class CreditCardPayment implements RefundablePayment {
    @Override
    public void pay(double amount) {
        System.out.println("Processing credit card: " + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refunding credit card: " + amount);
    }
}

class PayPalPayment implements RefundablePayment {
    @Override
    public void pay(double amount) {
        System.out.println("Processing PayPal: " + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refunding PayPal: " + amount);
    }
}

class BankPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Processing bank transfer: " + amount);
    }
}

class CryptoPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Processing crypto transfer: " + amount);
    }
}

class PaymentService {
    public void processPayment(PaymentMethod method, double amount) {
        method.pay(amount);
    }

    public void processRefund(RefundablePayment method, double amount) {
        method.refund(amount);
    }
}

class OrderRepository {
    public void save(double amount, String email) {
        System.out.println("Saving order of $" + amount + " for " + email);
    }
}

class EmailService {
    public void sendConfirmation(String email, double amount) {
        System.out.println("Sending email to " + email + " for $" + amount);
    }
}

class LoggerService {
    public void log(String message) {
        System.out.println("System: " + message);
    }
}


class OrderService {
    private final DiscountService discountService = new DiscountService();
    private final PaymentService paymentService = new PaymentService();
    private final OrderRepository orderRepository = new OrderRepository();
    private final EmailService emailService = new EmailService();
    private final LoggerService loggerService = new LoggerService();

    public void checkout(PaymentMethod paymentType, double amount, String email) {
        double finalAmount = discountService.applyDiscount(amount);
        paymentService.processPayment(paymentType, finalAmount);
        orderRepository.save(finalAmount, email);
        emailService.sendConfirmation(email, finalAmount);
        loggerService.log("Checkout completed for " + email);
    }

    public void refund(RefundablePayment paymentType, double amount) {
        paymentService.processRefund(paymentType, amount);
        loggerService.log("Refund processed: " + amount);
    }
}

class Main {
    public static void main(String[] args) {
        System.out.println("Try Code Star");
    }
}