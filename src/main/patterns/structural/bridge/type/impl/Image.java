package patterns.structural.bridge.type.impl;

import patterns.structural.bridge.type.Type;
import patterns.structural.bridge.sender.Sender;

public class Image implements Type {
    private final String url;

    public Image(String url) {
        this.url = url;
    }

    @Override
    public String getContent() {
        return url;
    }
}
