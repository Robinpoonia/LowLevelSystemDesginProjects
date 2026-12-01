package Implementions;

import Interface.Notification;

public class WhatsAppNotification implements Notification {
    @Override
    public void Send(String Message) {
        System.out.println("WhatsApp "+ Message);
    }
}
