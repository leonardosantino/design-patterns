package patterns.structural.bridge.sender.impl;

import patterns.structural.bridge.sender.Sender;

public class Sms implements Sender {
    @Override
    public void send(String message) {
        System.out.println("Enviando SMS: " + message);
    }
}
