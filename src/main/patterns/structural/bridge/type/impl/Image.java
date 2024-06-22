package patterns.structural.bridge.type.impl;

import patterns.structural.bridge.type.Type;
import patterns.structural.bridge.sender.Sender;

public class Image implements Type {
    private final String message;

    public Image(String message) {
        this.message = message;
    }

    @Override
    public String getContent() {
        return message;
    }
}
