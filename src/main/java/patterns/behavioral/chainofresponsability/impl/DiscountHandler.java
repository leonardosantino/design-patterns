package patterns.behavioral.chainofresponsability.impl;

import patterns.behavioral.chainofresponsability.base.Base;

public class DiscountHandler extends Base {

    @Override
    public String handle(String obj) {
        return "Discount -> " + super.handle(obj);
    }
}
