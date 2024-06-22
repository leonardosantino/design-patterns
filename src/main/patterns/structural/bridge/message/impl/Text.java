package patterns.structural.bridge.message.impl;

import patterns.structural.bridge.message.Message;
import patterns.structural.bridge.sender.Sender;

public class Text extends Message {

    public Text(Sender sender) {
        super(sender);
    }

    @Override
    public void send(String message) {
        sender.send(message);
    }
}
