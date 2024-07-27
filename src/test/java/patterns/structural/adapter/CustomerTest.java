package patterns.structural.adapter;

import org.junit.jupiter.api.Test;
import patterns.structural.adapter.customer.Customer;

import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    @Test
    void getData() {
        Customer customer = new Customer("John", 30, true);

        IMap adapter = new Adapter(customer);

        assertEquals(customer.getData().name(), adapter.getData().get("name"));
        assertEquals(String.valueOf(customer.getData().age()), adapter.getData().get("age"));
        assertEquals(String.valueOf(customer.getData().isActive()), adapter.getData().get("isActive"));
    }
}