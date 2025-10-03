package notification;

import channel.Channel;

public class AlertNotification extends Notification {
    public AlertNotification(Channel channel) {
        super(channel);
    }

    @Override
    public void notify(String title, String message) {
        String prefixedTitle = "ALERT: " + title;
        channel.send(prefixedTitle, message);
    }
}


