// DIP Practice Exercise — starter code. OrderProcessor constructs its own
// MySQLDatabase, so swapping storage (or testing without a real DB) means
// editing OrderProcessor itself. See README.md in this folder for the full
// task and requirements.

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

interface OrderRepository {
    void save(String order);
}

class MySQLOrderRepository implements OrderRepository {
    @Override
    public void save(String order) {
        System.out.println("Saving order to MySQL: " + order);
    }
}

class MongoOrderRepository implements OrderRepository {
    @Override
    public void save(String order) {
        System.out.println("Saving order to MongoDB: " + order);
    }
}

class InMemoryOrderRepository implements OrderRepository {
    private final List<String> savedOrders = new ArrayList<>();

    @Override
    public void save(String order) {
        savedOrders.add(order);
    }

    public List<String> getSavedOrders() {
        return Collections.unmodifiableList(savedOrders);  // yeni oyrendim bu methodu maraqliymis)
    }
}

class OrderProcessor {
    private final OrderRepository repository;

    public OrderProcessor(OrderRepository repository) {
        this.repository = repository;
    }

    public void process(String order) {
        System.out.println("Processing order: " + order);
        repository.save(order);
    }
}

public class Starter {
    public static void main(String[] args) {

        InMemoryOrderRepository inMemoryRepo = new InMemoryOrderRepository();
        OrderProcessor testProcessor = new OrderProcessor(inMemoryRepo);
        testProcessor.process("Order #1001");

        System.out.println("Saved in memory: " + inMemoryRepo.getSavedOrders());
        System.out.println();

        OrderRepository mysqlRepo = new MySQLOrderRepository();
        OrderProcessor prodProcessor = new OrderProcessor(mysqlRepo);
        prodProcessor.process("Order #1002");
    }
}
