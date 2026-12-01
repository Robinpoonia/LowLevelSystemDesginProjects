package Implementions;

import Interface.Notification;

public class EmailNotification implements Notification {
    @Override
    public void Send(String Message) {
        System.out.println("Email " + Message);
    }
}
