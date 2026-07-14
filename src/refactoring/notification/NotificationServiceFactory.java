package refactoring.notification;

import java.util.HashMap;
import java.util.Map;

public class NotificationServiceFactory {
    private final Map<String, NotificationService> services = new HashMap<>();

    public void register(String channel, NotificationService service) {
        services.put(channel, service);
    }

    public NotificationService getService(String channel) {
        if (!services.containsKey(channel)) {
            throw new IllegalArgumentException("Unsupported notification channel: " + channel);
        }
        return services.get(channel);
    }
}
