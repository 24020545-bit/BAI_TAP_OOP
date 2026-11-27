package Bai2bonus;

interface Notifier {
    void send(String msg);
}

class EmailNotifier implements Notifier {
    @Override
    public void send(String msg) {
        System.out.println("Email: " + msg);
    }
}

abstract class NotifierDecorator implements Notifier {
    protected Notifier component;

    public NotifierDecorator(Notifier component) {
        this.component = component;
    }

    @Override
    public void send(String msg) {
        component.send(msg);
    }
}

class SMSNotifier extends NotifierDecorator {
    public SMSNotifier(Notifier component) {
        super(component);
    }

    @Override
    public void send(String msg) {
        super.send(msg);
        System.out.println("SMS: " + msg);
    }
}

class FacebookNotifier extends NotifierDecorator {
    public FacebookNotifier(Notifier component) {
        super(component);
    }

    @Override
    public void send(String msg) {
        super.send(msg);
        System.out.println("Facebook: " + msg);
    }
}

public class Main {
    public static void main(String[] args) {
        Notifier n = new EmailNotifier();

        n = new FacebookNotifier(n);
        n = new SMSNotifier(n);

        n.send("Hello");
    }
}