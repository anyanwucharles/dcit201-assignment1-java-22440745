public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }

    @Override
    public boolean isValidRecipient() {
        String addr = getRecipient();
        int atIndex = addr.indexOf('@');
        if (atIndex <= 0) {
            return false;
        }
        int dotIndex = addr.indexOf('.', atIndex + 1);
        return dotIndex > atIndex + 1 && dotIndex < addr.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[EMAIL] Scheduled for %s to %s.", dateTime, getRecipient());
    }
}