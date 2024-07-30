package patterns.behavioral.strategy.context;

import patterns.behavioral.strategy.strategy.Strategy;

public class Context {
    private Strategy strategy;

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public String execute() {
        return strategy.execute();
    }
}
