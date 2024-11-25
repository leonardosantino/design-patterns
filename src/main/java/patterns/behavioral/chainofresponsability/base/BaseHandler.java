package patterns.behavioral.chainofresponsability.base;

import patterns.behavioral.chainofresponsability.handler.IHandler;
import patterns.behavioral.chainofresponsability.impl.data.Obj;

public abstract class BaseHandler implements IHandler {
    protected IHandler next;

    @Override
    public void setNext(IHandler handler) {
        this.next = handler;
    }

    @Override
    public Obj handle(Obj obj) {
        if (next == null) return obj;

        return next.handle(obj);
    }
}
