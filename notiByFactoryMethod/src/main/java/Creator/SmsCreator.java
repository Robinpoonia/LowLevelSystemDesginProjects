package Creator;

import Implementions.SmsNotification;
import Interface.Notification;

public class SmsCreator extends NotificationCreator{
    @Override
    Notification createNotification() {
        return new SmsNotification();
    }
}
