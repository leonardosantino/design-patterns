package patterns.behavioral.strategy.impl;

import patterns.behavioral.strategy.strategy.Strategy;

public class SecondStrategy  implements Strategy {

        @Override
        public String execute() {
            return "Second Strategy";
        }
}
