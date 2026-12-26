// Name: Theophilus Yalley
// Student ID: 22451820
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS
        service.add(new SmsNotification(
                "0241234567",
                "Your registration has been completed successfully."
        ));

        // SMS longer than 160 characters
        service.add(new SmsNotification(
                "0551234567",
                "This is a very long notification message designed to test the SMS charging system. "
                + "It contains more than 160 characters so that the system charges for two SMS messages."
        ));

        // Invalid SMS
        service.add(new SmsNotification(
                "12345",
                "This SMS has an invalid phone number."
        ));

        // Valid Email
        service.add(new EmailNotification(
                "student@example.com",
                "Your examination timetable is now available."
        ));

        // Valid Push Notification
        service.add(new PushNotification(
                "tok_123456789",
                "You have received a new announcement."
        ));

        // Send all notifications
        System.out.println("===== SENDING NOTIFICATIONS =====");

        double totalCost = service.sendAll();

        System.out.printf("%nTotal notification cost: GHS %.2f%n", totalCost);

        // Schedule valid schedulable notifications
        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

        service.scheduleAll("2026-12-27 09:00 AM");
    }
   
    }