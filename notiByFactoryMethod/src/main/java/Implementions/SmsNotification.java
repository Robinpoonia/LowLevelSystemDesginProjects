package Implementions;

import Interface.Notification;

public class SmsNotification implements Notification {
    @Override
    public void Send(String Message) {
        System.out.println("SMS "+ Message);
    }
}
