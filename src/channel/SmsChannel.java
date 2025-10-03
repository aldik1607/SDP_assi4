package channel;

public class SmsChannel implements Channel {
    private final String senderId;

    public SmsChannel(String senderId) {
        this.senderId = senderId;
    }

    @Override
    public void send(String title, String message) {
        System.out.println("[SMS] from=" + senderId + ": " + title + " - " + message);
    }
}


