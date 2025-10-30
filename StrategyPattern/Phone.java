package StrategyPattern;

interface Notification{
   void sendNotification(String call, String text);
}
class CallNotification implements Notification{
    @Override
    public void sendNotification(String call, String text){
        if(call != null){
            System.out.println("Phone is Ringing " + call);
        }
        else{
          System.out.println("Empty!!!");  
        }
    }
}
class TextNotification implements Notification{
    @Override
    public void sendNotification(String call, String text){
        if(text != null){
            System.out.println("Text notification " + text);
        }
        else{
          System.out.println("Empty!!!");  
        }
    }
}
public class Phone {
    private Notification notification;

    public Phone(Notification notification){
        this.notification = notification;
    }

    public void notice(String call, String text){
        notification.sendNotification(call, text);
    }

    public static void main(String[] args) {
        Phone n1 = new Phone(new CallNotification());
        n1.notice(" from Grameenphone !!!", "");

        Phone n2 = new Phone(new TextNotification());
        n2.notice("" ,"on Grameenphone");
    }
}
