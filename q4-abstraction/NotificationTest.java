// Name: Ebenezer Baidoo | Student ID: 22479891 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "This is a normal SMS notice."));
        service.add(new SmsNotification("0201234567", "This message is deliberately longer than one hundred and sixty characters. It helps show that a long SMS is charged for each block of one hundred and sixty characters, including a partial block."));
        service.add(new EmailNotification("student@example.com", "Your lecture starts at 9 am."));
        service.add(new EmailNotification("not-an-email", "This recipient is invalid."));
        service.add(new PushNotification("tok_12345678", "A new notice is available."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2026-12-29 09:00");
    }
}
