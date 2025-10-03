package channel;

public class EmailChannel implements Channel {
    private final String from;

    public EmailChannel(String from) {
        this.from = from;
    }

    @Override
    public void send(String title, String message) {
        System.out.println("[EMAIL] from=" + from + ", subject=" + title + ", body=" + message);
    }
}


