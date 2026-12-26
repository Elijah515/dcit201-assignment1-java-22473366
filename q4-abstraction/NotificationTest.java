// Name: Asamoah Elijah Adofo
// Student ID: 22473366
// Question: 4

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS
        service.add(new SmsNotification(
                "0241234567",
                "Your registration was successful."
        ));

        // SMS longer than 160 characters
        service.add(new SmsNotification(
                "0201234567",
                "Dear student, this is a reminder that your registration deadline is approaching. Please ensure that you complete all required registration procedures before the deadline to avoid any inconvenience."
        ));

        // Valid Email
        service.add(new EmailNotification(
                "student@gmail.com",
                "Your examination timetable is available."
        ));

        // Valid Push notification
        service.add(new PushNotification(
                "tok_1234567890",
                "You have a new notification."
        ));

        // Invalid recipient
        service.add(new SmsNotification(
                "12345",
                "This message should fail."
        ));

        System.out.println("=== Sending Notifications ===");

        double totalCost = service.sendAll();

        System.out.printf("Total Notification Cost: GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling Notifications ===");

        service.scheduleAll("2026-12-27 09:00");


    }
}