package patterns.behavioral.chainofresponsability.impl;

import patterns.behavioral.chainofresponsability.base.Base;

public class InventoryHandler extends Base {

    @Override
    public String handle(String obj) {
        return "Inventory -> " + super.handle(obj);
    }
}
