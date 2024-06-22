package patterns.structural.adapter.customer;

public class Customer implements IData {
    private final String name;
    private final int age;
    private final boolean isActive;

    public Customer(String name, int age, boolean isActive) {
        this.name = name;
        this.age = age;
        this.isActive = isActive;
    }

    @Override
    public Data getData() {
        return new Data(name, age, isActive);
    }
}
