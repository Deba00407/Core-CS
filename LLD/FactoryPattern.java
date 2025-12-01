// Taking example of a Notification Service

interface NotificationInterface {
    public String send(String message);
}

class WhatsAppNotification implements NotificationInterface{
    @Override
    public String send(String message_content){
        String out = String.format("Sending via WhatsApp: %s", message_content);
        return out;
    }
}

class SMSNotification implements NotificationInterface{
    @Override
    public String send(String message_content){
        String out = String.format("Sending via SMS: %s", message_content);
        return out;
    }
}

class EmailNotification implements NotificationInterface{
    @Override
    public String send(String message_content){
        String out = String.format("Sending via Email: %s", message_content);
        return out;
    }
}

class NotificationModeHelper{
    public static String getNotification(String mode, String message){
        switch (mode) {
            case "Email":
                return (new EmailNotification().send(message));

            case "SMS":
                return (new SMSNotification().send(message));

            case "WhatsApp":
                return (new WhatsAppNotification().send(message));
        
            default: 
                return "No mode specified";
        }
    }
}

class NotificationService{
    private String message;
    String[] sendModes;

    NotificationService(String message, String[] sendModes){
        this.message = message;
        this.sendModes = sendModes;
    }

    public void sendMessage(){
        for(String sending_mode: sendModes){
            log(sending_mode);
        }
    }

    public void log(String mode){
        System.out.println(NotificationModeHelper.getNotification(mode, message));
    }
}


public class FactoryPattern {
    public static void main(String[] args) {
        NotificationService ns = new NotificationService("Hello from Debanjan", new String[]{"SMS", "Email"});

        ns.sendMessage();
    }
}
