package patterns.structural.bridge.sender.impl;

import patterns.structural.bridge.sender.Sender;

public class Email implements Sender {
    @Override
    public void send(String message) {
        System.out.println("Enviando email: " + message);
    }
}
