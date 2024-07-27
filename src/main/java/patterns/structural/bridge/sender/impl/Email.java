package patterns.structural.bridge.sender.impl;

import patterns.structural.bridge.type.Type;
import patterns.structural.bridge.sender.Sender;

public class Email extends Sender {
    public Email(Type type) {
       super(type);
    }

    @Override
    public Type send() {
       return type;
    }
}
