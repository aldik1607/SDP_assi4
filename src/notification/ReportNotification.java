package notification;

import channel.Channel;

public class ReportNotification extends Notification {
    public ReportNotification(Channel channel) {
        super(channel);
    }

    @Override
    public void notify(String title, String message) {
        String formattedMessage = "\n===== REPORT =====\n" + message + "\n==================";
        channel.send(title, formattedMessage);
    }
}


