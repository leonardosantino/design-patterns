package patterns.structural.adapter;

import patterns.structural.adapter.customer.Customer;

import java.util.Map;

public class Adapter implements IMap {
    private final Customer customer;

    public Adapter(Customer customer) {
        this.customer = customer;
    }

    @Override
    public Map<String, String> getData() {
        return Map.of(
                "name", customer.getData().name(),
                "age", String.valueOf(customer.getData().age()),
                "isActive", String.valueOf(customer.getData().isActive())
        );
    }
}
