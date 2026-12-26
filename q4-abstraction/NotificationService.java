// Name: Theophilus Yalley
// Student ID: 22451820
// Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    public NotificationService() {
        notifications = new ArrayList<>();
    }

    // Add a notification
    public void add(Notification notification) {
        notifications.add(notification);
    }

    // Send all notifications and calculate total cost
    public double sendAll() {

        double totalCost = 0;

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    // Schedule valid notifications that are schedulable
    public void scheduleAll(String dateTime) {

        for (Notification notification : notifications) {

            if (notification.isValidRecipient()
                    && notification instanceof Schedulable schedulable) {

                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}