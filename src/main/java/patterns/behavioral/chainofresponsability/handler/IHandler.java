package patterns.behavioral.chainofresponsability.handler;

import patterns.behavioral.chainofresponsability.impl.data.Obj;

public interface IHandler {
    void setNext(IHandler handler);

    Obj handle(Obj obj);
}
