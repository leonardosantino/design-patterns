package patterns.structural.bridge.message;

import org.junit.jupiter.api.Test;
import patterns.structural.bridge.message.impl.Text;
import patterns.structural.bridge.sender.Sender;
import patterns.structural.bridge.sender.impl.Email;

class TextTest {

    @Test
    void send() {
        Sender sender = new Email();
        Message text = new Text(sender);

        text.send("This is a sms message");
    }
}