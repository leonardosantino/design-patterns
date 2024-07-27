package patterns.structural.proxy.proxy;

import patterns.structural.proxy.service.IService;

public class Proxy implements IService {
    private final IService service;

    public Proxy(IService service) {
        this.service = service;
    }

    @Override
    public double pay(double amount) {
        if (amount > 10_000) {
            throw new IllegalArgumentException("Amount is too high");
        }
        return service.pay(amount);
    }
}
