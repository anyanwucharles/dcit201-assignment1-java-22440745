public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // Valid SMS (under 160 chars)
        service.add(new SmsNotification("0244123456", "Lecture starts at 8:00 AM."));

        // Valid SMS (over 160 chars -> 2 segments = GHS 0.10)
        String longSms = "A".repeat(165);
        service.add(new SmsNotification("0551234567", longSms));

        // Valid Email
        service.add(new EmailNotification("student@ug.edu.gh", "Mid-semester timetable released."));

        // Valid Push (not Schedulable)
        service.add(new PushNotification("tok_9876543210", "New announcement posted."));

        // Invalid recipient (bad phone number)
        service.add(new SmsNotification("12345", "This should fail validation."));

        System.out.println("--- Sending All ---");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost (valid notifications): GHS %.2f%n", totalCost);

        System.out.println("\n--- Scheduling Valid Schedulable Notifications ---");
        service.scheduleAll("2026-12-28 09:00");
    }
}