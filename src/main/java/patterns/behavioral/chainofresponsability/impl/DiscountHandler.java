package patterns.behavioral.chainofresponsability.impl;

import patterns.behavioral.chainofresponsability.base.BaseHandler;
import patterns.behavioral.chainofresponsability.impl.data.Obj;

public class DiscountHandler extends BaseHandler {

    @Override
    public Obj handle(Obj obj) {
        obj.setDiscount("20%");

        return super.handle(obj);
    }
}
