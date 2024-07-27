package patterns.behavioral.chainofresponsability.base;

import patterns.behavioral.chainofresponsability.handler.IHandler;

public abstract class Base implements IHandler {
    protected IHandler next;

    @Override
    public void setNext(IHandler handler) {
        this.next = handler;
    }

    @Override
    public String handle(String obj) {
        if (next == null) return "finish";

        return next.handle(obj);
    }
}
