import java.util.ArrayList;
import java.util.List;

public class vtcw_design_a_real_t {

    // Data Model for Notifier
    static class Notifier {
        private String id;
        private String message;
        private String type; // info, warning, error
        private long timestamp;

        public Notifier(String id, String message, String type) {
            this.id = id;
            this.message = message;
            this.type = type;
            this.timestamp = System.currentTimeMillis();
        }

        public String getId() {
            return id;
        }

        public String getMessage() {
            return message;
        }

        public String getType() {
            return type;
        }

        public long getTimestamp() {
            return timestamp;
        }
    }

    // Data Model for NotificationHub
    static class NotificationHub {
        private List<Notifier> notifiers;

        public NotificationHub() {
            this.notifiers = new ArrayList<>();
        }

        public void addNotifier(Notifier notifier) {
            this.notifiers.add(notifier);
        }

        public List<Notifier> getNotifiers() {
            return notifiers;
        }
    }

    public static void main(String[] args) {
        // Create a NotificationHub
        NotificationHub hub = new NotificationHub();

        // Create Notifiers and add to hub
        hub.addNotifier(new Notifier("NTF001", "System is running low on memory.", "warning"));
        hub.addNotifier(new Notifier("NTF002", " Disk space is running out.", "error"));
        hub.addNotifier(new Notifier("NTF003", "System updated successfully.", "info"));

        // Print all notifiers in the hub
        for (Notifier notifier : hub.getNotifiers()) {
            System.out.println("Notifier ID: " + notifier.getId());
            System.out.println("Message: " + notifier.getMessage());
            System.out.println("Type: " + notifier.getType());
            System.out.println("Timestamp: " + notifier.getTimestamp());
            System.out.println("---------------------------");
        }
    }
}