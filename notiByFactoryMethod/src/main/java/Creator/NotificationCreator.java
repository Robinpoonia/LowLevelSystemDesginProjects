package Creator;

import Interface.Notification;

public abstract class NotificationCreator {
//    factory Method
    abstract Notification createNotification();

    // Business logic
    public void notifyUser(String message) {
        Notification notification = createNotification();
        notification.Send(message);
    }
}
