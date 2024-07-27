package patterns.structural.facade.subsystem;

public class Inventory {

    public boolean isAvailable(String product) {
        return product != null;
    }
}
