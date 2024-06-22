package patterns.structural.bridge.message;

import patterns.structural.bridge.sender.Sender;

public abstract class Message {
    protected Sender sender;

    public Message(Sender sender) {
        this.sender = sender;
    }

    public abstract void send(String message);
}
