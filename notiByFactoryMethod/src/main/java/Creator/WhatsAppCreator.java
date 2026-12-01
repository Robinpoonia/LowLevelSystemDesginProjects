package Creator;

import Implementions.WhatsAppNotification;
import Interface.Notification;

public class WhatsAppCreator extends NotificationCreator{
    @Override
    Notification createNotification() {
        return new WhatsAppNotification();
    }
}
