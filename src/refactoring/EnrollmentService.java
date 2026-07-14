package refactoring;

import java.util.Objects;

import refactoring.model.Course;
import refactoring.model.Enrollment;
import refactoring.model.Student;
import refactoring.notification.NotificationService;
import refactoring.payment.PaymentProcessor;
import refactoring.strategy.DiscountStrategy;

public class EnrollmentService {
    private final DiscountStrategy discountStrategy;
    private final PaymentProcessor paymentProcessor;
    private final NotificationService notificationService;

    public EnrollmentService(
            DiscountStrategy discountStrategy,
            PaymentProcessor paymentProcessor,
            NotificationService notificationService) {
        this.discountStrategy = Objects.requireNonNull(discountStrategy, "discountStrategy must not be null");
        this.paymentProcessor = Objects.requireNonNull(paymentProcessor, "paymentProcessor must not be null");
        this.notificationService = Objects.requireNonNull(notificationService, "notificationService must not be null");
    }

    public Enrollment enroll(Student student, Course course) {
        double fee = discountStrategy.apply(course.getPrice());

        paymentProcessor.process(fee);

        student.addAccess(course.getId());
        notificationService.sendWelcomeMessage(student.getName(), course.getTitle());

        return new Enrollment(student, course, fee);
    }
}