package notification;

import channel.Channel;

public abstract class Notification {
    protected Channel channel;

    protected Notification(Channel channel) {
        this.channel = channel;
    }

    public void setChannel(Channel channel) {
        this.channel = channel;
    }

    public abstract void notify(String title, String message);
}


