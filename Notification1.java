class Notification {
    void send() {
        System.out.println("Send notification");
    }
}

class Email extends Notification {
    void send() {
        System.out.println("Send Email");
    }
}

class SMS extends Notification {
    void send() {
        System.out.println("Send SMS");
    }
}

public class Notification1{
    public static void main(String[] args) {
        
        Notification n;

        n = new Email();   
        n.send();

        n = new SMS();    
        n.send();
    }
}