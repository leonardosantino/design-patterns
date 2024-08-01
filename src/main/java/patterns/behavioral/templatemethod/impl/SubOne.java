package patterns.behavioral.templatemethod.impl;

import patterns.behavioral.templatemethod.abstractclass.AbstractClass;

public class SubOne extends AbstractClass {
    @Override
    protected void stepOne() {
        steps.add("Sub one step one");
    }

    @Override
    protected void stepTwo() {
        steps.add("Sub one step two");
    }
}
