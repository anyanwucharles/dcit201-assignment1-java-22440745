public abstract class Notification {
    private final String recipient;
    private final String message;

    protected Notification(String recipient, String message) {
        this.recipient = recipient == null ? "" : recipient;
        this.message = message == null ? "" : message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return String.format("[%s] Failed to send to '%s': invalid recipient.", getChannel(), recipient);
        }

        String preview = message.length() > 30
                ? message.substring(0, 30) + "..."
                : message;

        return String.format(
                "[%s] Sent to %s | Message: \"%s\" | Cost: GHS %.2f",
                getChannel(),
                recipient,
                preview,
                getCost()
        );
    }
}