package refactoring.notification;

public class EmailNotificationService implements NotificationService {
    @Override
    public void sendWelcomeMessage(String studentName, String courseTitle) {
        System.out.println("Sending welcome email to " + studentName + " for course " + courseTitle);
    }
}
