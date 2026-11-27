package Bai2;

interface Notification {
    void send(String msg);
}

class EmailNotification implements Notification {
    @Override
    public void send(String msg) {
        System.out.println("Email: " + msg);
    }
}

class SmsNotification implements Notification {
    @Override
    public void send(String msg) {
        System.out.println("SMS: " + msg);
    }
}

abstract class NotificationApp {
    public void notifyUser(String msg) {
        Notification notification = createNotification();
        notification.send(msg);
    }

    public abstract Notification createNotification();
}

class EmailApp extends NotificationApp {
    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}

class SmsApp extends NotificationApp {
    @Override
    public Notification createNotification() {
        return new SmsNotification();
    }
}

public class Main {
    public static void main(String[] args) {
        NotificationApp app = new EmailApp();
        app.notifyUser("Hello via Email");

        app = new SmsApp();
        app.notifyUser("Hello via SMS");
    }
}