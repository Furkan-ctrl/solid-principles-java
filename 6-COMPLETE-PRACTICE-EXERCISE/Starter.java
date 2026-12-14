// Abstraction

interface DiscountPolicy{
    double applyDiscount(double amount);
}

interface PaymentMethod {
    void pay(double amount);
}

interface RefundablePayment extends PaymentMethod {
    void refund(double amount);
}

interface PaymentProcessor {
    void processPayment(PaymentMethod method, double amount);
    void processRefund(RefundablePayment method, double amount);
}

interface OrderRepository {
    void save(double amount, String email);
}

interface NotificationService {
    void sendConfirmation(String email, double amount);
}

interface Logger {
    void log(String message);
    void logError(String message, Exception e);
}

// Implementation

class CreditCardPayment implements RefundablePayment {
    @Override
    public void pay(double amount) {
        System.out.println("Processing credit card: $" + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refunding credit card: $" + amount);
    }
}

class PayPalPayment implements RefundablePayment {
    @Override
    public void pay(double amount) {
        System.out.println("Processing PayPal: $" + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refunding PayPal: $" + amount);
    }
}

class BankPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Processing bank transfer: $" + amount);
    }
}

class CryptoPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Processing crypto transfer: $" + amount);
    }
}

class PercentageDiscountService implements DiscountPolicy {
    @Override
    public double applyDiscount(double amount) {
        if (amount > 1000) {
            return amount * 0.9;
        }
        return amount;
    }
}

class PaymentService implements PaymentProcessor {
    @Override
    public void processPayment(PaymentMethod method, double amount) {
        method.pay(amount);
    }

    @Override
    public void processRefund(RefundablePayment method, double amount) {
        method.refund(amount);
    }
}

class DatabaseOrderRepository implements OrderRepository {
    @Override
    public void save(double amount, String email) {
        System.out.println("Saving order of $" + amount + " for " + email);
    }
}

class EmailService implements NotificationService {
    @Override
    public void sendConfirmation(String email, double amount) {
        System.out.println("Sending email to " + email + " for $" + amount);
    }
}

class LoggerService implements Logger {
    @Override
    public void log(String message) {
        System.out.println("[SYSTEM]: " + message);
    }

    @Override
    public void logError(String message, Exception e) {
        System.err.println("[FAILURE]: " + message + " | Reason: " + e.getMessage());
    }
}

// For future analytics without modifying OrderService
class AnalyticsLoggerDecorator implements Logger {
    private final Logger wrappedLogger;

    public AnalyticsLoggerDecorator(Logger wrappedLogger) {
        this.wrappedLogger = wrappedLogger;
    }

    @Override
    public void log(String message) {
        wrappedLogger.log(message);
        System.out.println("[ANALYTICS EVENT]: " + message);
    }

    @Override
    public void logError(String message, Exception e) {
        wrappedLogger.logError(message, e);
        System.out.println("[ANALYTICS FAILURE EVENT]: " + message);
    }
}


class OrderService {
    private final DiscountPolicy discountPolicy;
    private final PaymentProcessor paymentService;
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;
    private final Logger logger;

    //Constructor injection
    public OrderService(
            DiscountPolicy discountPolicy,
            PaymentProcessor paymentService,
            OrderRepository orderRepository,
            NotificationService notificationService,
            Logger logger) {
        this.discountPolicy = discountPolicy;
        this.paymentService = paymentService;
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
        this.logger = logger;
    }

    public void checkout(PaymentMethod paymentType, double amount, String email) {
        try {
            double finalAmount = discountPolicy.applyDiscount(amount);
            paymentService.processPayment(paymentType, finalAmount);
            orderRepository.save(finalAmount, email);
            notificationService.sendConfirmation(email, finalAmount);
            logger.log("Checkout completed for " + email + " ($" + finalAmount + ")");
        } catch (Exception e) {
            logger.logError("Checkout failed for " + email, e);
            throw e;
        }
    }

    public void refund(RefundablePayment paymentType, double amount) {
        try {
            paymentService.processRefund(paymentType, amount);
            logger.log("Refund processed: $" + amount);
        } catch (Exception e) {
            logger.logError("Refund failed for $" + amount, e);
            throw e;
        }
    }
}

class Main {
    public static void main(String[] args) {

        DiscountPolicy discount = new PercentageDiscountService();
        PaymentProcessor paymentProcessor = new PaymentService();
        OrderRepository repository = new DatabaseOrderRepository();
        NotificationService notifier = new EmailService();
        Logger logger = new AnalyticsLoggerDecorator(new LoggerService());

        OrderService orderService = new OrderService(discount, paymentProcessor, repository, notifier, logger);

        RefundablePayment creditCard = new CreditCardPayment();
        orderService.checkout(creditCard, 1200.0, "furkan@example.com");
        orderService.refund(creditCard, 500.0);

        System.out.println("---");

        PaymentMethod crypto = new CryptoPayment();
        orderService.checkout(crypto, 800.0, "bob@example.com");

    }
}
