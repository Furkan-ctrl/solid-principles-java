class DiscountService{
    public double applyDiscount(double amount) {
        if (amount > 1000) {
            return amount * 0.9;
        }
        return amount;
    }
}

class PaymentService {
    public void processPayment(String paymentType) {
        if(paymentType.equals("credit")) {
            System.out.println("Processing credit card");
        } else if(paymentType.equals("paypal")) {
            System.out.println("Processing PayPal");
        } else if(paymentType.equals("bank")) {
            System.out.println("Processing bank transfer");
        }
    }

    public void processRefund(String paymentType, double amount) {
        if (paymentType.equals("credit") || paymentType.equals("paypal")) {
            System.out.println("Refund processed: " + amount);
        } else {
            throw new RuntimeException("Refund not supported");
        }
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

    public void checkout(String paymentType, double amount, String email) {
        double finalAmount = discountService.applyDiscount(amount);
        paymentService.processPayment(paymentType);
        orderRepository.save(finalAmount, email);
        emailService.sendConfirmation(email, finalAmount);
        loggerService.log("Checkout completed for " + email);
    }

    public void refund(String paymentType, double amount) {
        paymentService.processRefund(paymentType, amount);
        loggerService.log("Refund processed: " + amount);
    }
}

class Main {
    public static void main(String[] args) {
        System.out.println("Try Code Star");
    }
}