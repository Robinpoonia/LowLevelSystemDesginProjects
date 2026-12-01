package Creator;

import Implementions.EmailNotification;
import Interface.Notification;

public class EmailCreator extends NotificationCreator{
    @Override
    Notification createNotification() {
        return new EmailNotification();
    }
}
