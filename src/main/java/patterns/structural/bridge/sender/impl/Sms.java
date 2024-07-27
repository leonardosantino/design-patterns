package patterns.structural.bridge.sender.impl;

import patterns.structural.bridge.sender.Sender;
import patterns.structural.bridge.type.Type;

public class Sms extends Sender {
    public Sms(Type type) {
        super(type);
    }

    @Override
    public Type send() {
        return type;
    }
}
