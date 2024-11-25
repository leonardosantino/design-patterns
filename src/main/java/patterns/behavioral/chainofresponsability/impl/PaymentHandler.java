package patterns.behavioral.chainofresponsability.impl;

import patterns.behavioral.chainofresponsability.base.BaseHandler;
import patterns.behavioral.chainofresponsability.impl.data.Obj;

public class PaymentHandler extends BaseHandler {

    @Override
    public Obj handle(Obj obj) {
        obj.setPayment("30");

        return super.handle(obj);
    }
}
