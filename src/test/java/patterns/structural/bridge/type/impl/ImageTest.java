package patterns.structural.bridge.type.impl;

import org.junit.jupiter.api.Test;
import patterns.structural.bridge.sender.Sender;
import patterns.structural.bridge.sender.impl.Sms;
import patterns.structural.bridge.type.Type;

import static org.junit.jupiter.api.Assertions.*;

class ImageTest {

    @Test
    void getContent() {
        Type image = new Image("https://www.google.com/image.png");
        Sender Sms = new Sms(image);

        var send = Sms.send();

        assertEquals(send.getContent(), image.getContent());
    }
}