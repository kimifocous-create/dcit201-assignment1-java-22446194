// Name: Manaf Sulemani | Student ID: 22446194 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lecture moved to 2pm"));
        service.add(new SmsNotification("0209876543",
                "Reminder: DCIT 201 assignment submission. ".repeat(5)));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are now available"));
        service.add(new PushNotification("tok_abc123456", "Library closes at 10pm today"));
        service.add(new SmsNotification("12345", "This one should fail"));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 09:00");
    }
}
