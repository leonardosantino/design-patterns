package patterns.structural.proxy.service;

public class Service implements IService {

    @Override
    public double pay(double amount) {
        return amount;
    }
}
