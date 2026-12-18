class Notification {

    protected String recipient;
    protected String message;

    Notification(String recipient,
                 String message) {

        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println(message);
    }
}

class EmailNotification
        extends Notification {

    String subject;
    boolean attachment;

    EmailNotification(
            String recipient,
            String message,
            String subject,
            boolean attachment) {

        super(recipient, message);

        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(
            EmailNotification e) {

        this(
                e.recipient,
                e.message,
                e.subject,
                e.attachment);
    }

    @Override
    void send() {

        System.out.println(
                "EMAIL -> "
                        + recipient);

        System.out.println(
                "Subject : "
                        + subject);

        System.out.println(
                "Message : "
                        + message);
    }
}

class SMSNotification
        extends Notification {

    String phone;
    int limit;

    SMSNotification(
            String recipient,
            String message,
            String phone,
            int limit) {

        super(recipient, message);

        this.phone = phone;
        this.limit = limit;

        if (message.length() > limit) {
            this.message =
                    message.substring(0, limit);
        }
    }

    SMSNotification(
            SMSNotification s) {

        this(
                s.recipient,
                s.message,
                s.phone,
                s.limit);
    }

    @Override
    void send() {

        System.out.println(
                "SMS -> "
                        + phone);

        System.out.println(
                "Message : "
                        + message);
    }
}

class PushNotification
        extends Notification {

    String deviceId;
    String priority;

    PushNotification(
            String recipient,
            String message,
            String deviceId,
            String priority) {

        super(recipient, message);

        this.deviceId = deviceId;
        this.priority = priority;
    }

    PushNotification(
            PushNotification p) {

        this(
                p.recipient,
                p.message,
                p.deviceId,
                p.priority);
    }

    @Override
    void send() {

        System.out.println(
                "PUSH -> "
                        + deviceId);

        System.out.println(
                "Priority : "
                        + priority);

        System.out.println(
                "Message : "
                        + message);
    }
}

public class NotificationSystem {

    public static void main(String[] args) {

        String msg =
                "Welcome to Online Shopping Platform";

        EmailNotification email =
                new EmailNotification(
                        "Harry",
                        msg,
                        "Greetings",
                        true);

        SMSNotification sms =
                new SMSNotification(
                        "Harry",
                        msg,
                        "9876543210",
                        20);

        PushNotification push =
                new PushNotification(
                        "Harry",
                        msg,
                        "DEV101",
                        "HIGH");

        email.send();

        System.out.println();

        sms.send();

        System.out.println();

        push.send();
    }
}