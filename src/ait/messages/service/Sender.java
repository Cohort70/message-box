package ait.messages.service;

import ait.messages.model.MessageBox;

public class Sender implements Runnable {
    private final MessageBox messageBox;
    private final int nMessages;

    public Sender(MessageBox messageBox, int nMessages) {
        this.messageBox = messageBox;
        this.nMessages = nMessages;
    }

    @Override
    public void run() {
        for (int i = 0; i < nMessages; i++) {
            messageBox.post("message#" + i);
        }
    }
}
