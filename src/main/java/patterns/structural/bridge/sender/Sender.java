package patterns.structural.bridge.sender;

import patterns.structural.bridge.type.Type;

public abstract class Sender {
    protected final Type type;

    protected Sender(Type type) {
        this.type = type;
    }

    public abstract Type send();
}

