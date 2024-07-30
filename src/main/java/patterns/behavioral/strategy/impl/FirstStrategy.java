package patterns.behavioral.strategy.impl;

import patterns.behavioral.strategy.strategy.Strategy;

public class FirstStrategy implements Strategy {

    @Override
    public String execute() {
        return "First Strategy";
    }
}
