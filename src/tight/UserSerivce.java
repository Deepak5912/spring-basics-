package tight;

public class UserSerivce {
    NotificationService notificationService =  new NotificationService();
    public void notifyUser(String message) {
        notificationService.sendNotification("Notification Hello");
    }

}
