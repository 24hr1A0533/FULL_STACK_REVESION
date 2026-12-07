package Day12;

class Notification {

    void sendNotification() {
        System.out.println("Sending Notification...");
    }
}

class EmailNotification extends Notification {

    @Override
    void sendNotification() {
        System.out.println("Email Notification Sent Successfully");
    }
}

class SMSNotification extends Notification {

    @Override
    void sendNotification() {
        System.out.println("SMS Notification Sent Successfully");
    }
}

class PushNotification extends Notification {

    @Override
    void sendNotification() {
        System.out.println("Push Notification Sent Successfully");
    }
}

public class D12T19 {

    public static void main(String[] args) {

        Notification n1 = new EmailNotification();
        Notification n2 = new SMSNotification();
        Notification n3 = new PushNotification();

        n1.sendNotification();
        n2.sendNotification();
        n3.sendNotification();
    }
}