package patterns.behavioral.templatemethod.impl;

import patterns.behavioral.templatemethod.abstractclass.AbstractClass;

public class SubTwo extends AbstractClass {
    @Override
    protected void stepOne() {
        steps.add("Sub two step one");
    }

    @Override
    protected void stepTwo() {
        steps.add("Sub two step two");
    }
}
