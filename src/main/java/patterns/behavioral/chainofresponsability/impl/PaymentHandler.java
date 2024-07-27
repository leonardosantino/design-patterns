package patterns.behavioral.chainofresponsability.impl;

import patterns.behavioral.chainofresponsability.base.Base;

public class PaymentHandler extends Base {

    @Override
    public String handle(String obj) {
        return "Payment -> " + super.handle(obj);
    }
}
