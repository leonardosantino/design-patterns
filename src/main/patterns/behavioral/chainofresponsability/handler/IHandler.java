package patterns.behavioral.chainofresponsability.handler;

public interface IHandler {
    void setNext(IHandler handler);

    String handle(String obj);
}
