package patterns.structural.bridge.type.impl;

import org.junit.jupiter.api.Test;
import patterns.structural.bridge.type.Type;
import patterns.structural.bridge.sender.Sender;
import patterns.structural.bridge.sender.impl.Email;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TextTest {

    @Test
    void send() {
        Type text = new Text("This is a text message");
        Sender email = new Email(text);

        var send = email.send();

        assertEquals(text.getContent(), send.getContent());
    }
}