package patterns.structural.bridge.type.impl;

import patterns.structural.bridge.type.Type;

public class Text implements Type {
    private final String message;

    public Text(String message) {
       this.message = message;
    }

    @Override
    public String getContent() {
        return message;
    }
}
