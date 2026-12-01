import Creator.EmailCreator;
import Creator.NotificationCreator;
import Creator.SmsCreator;
import Creator.WhatsAppCreator;

public class Main {
    public static void main(String[] args) {

        NotificationCreator creator = new EmailCreator();
        creator.notifyUser("Hello!");

        creator = new SmsCreator();
        creator.notifyUser("Hello!");

        creator = new WhatsAppCreator();
        creator.notifyUser("Hello!");
    }
}