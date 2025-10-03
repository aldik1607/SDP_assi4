import channel.Channel;
import channel.EmailChannel;
import channel.SmsChannel;
import channel.PushChannel;
import notification.Notification;
import notification.AlertNotification;
import notification.ReportNotification;

public class Main {
    public static void main(String[] args) {
        Channel email = new EmailChannel("alerts@system.local");
        Channel sms = new SmsChannel("+1234567890");
        Channel push = new PushChannel("device-42");

        Notification alertViaEmail = new AlertNotification(email);
        Notification alertViaSms = new AlertNotification(sms);
        Notification reportViaPush = new ReportNotification(push);

        alertViaEmail.notify("High CPU", "CPU usage exceeded 90% on node-7");
        alertViaSms.notify("Disk Space", "Less than 5% free on /var");
        reportViaPush.notify("Daily Report", "Processed 12435 events. Errors: 2");
    }
}