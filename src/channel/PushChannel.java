package channel;

public class PushChannel implements Channel {
    private final String deviceToken;

    public PushChannel(String deviceToken) {
        this.deviceToken = deviceToken;
    }

    @Override
    public void send(String title, String message) {
        System.out.println("[PUSH] to=" + deviceToken + ": {title='" + title + "', message='" + message + "'}");
    }
}


