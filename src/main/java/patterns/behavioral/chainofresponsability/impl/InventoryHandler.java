package patterns.behavioral.chainofresponsability.impl;

import patterns.behavioral.chainofresponsability.base.BaseHandler;
import patterns.behavioral.chainofresponsability.impl.data.Obj;

public class InventoryHandler extends BaseHandler {

    @Override
    public Obj handle(Obj obj) {
        obj.setInventory("10");

        return super.handle(obj);
    }
}
