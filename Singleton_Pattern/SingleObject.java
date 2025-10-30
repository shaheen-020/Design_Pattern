package Singleton_Pattern;

public class SingleObject{
    private static SingleObject instance = new SingleObject();

    private SingleObject(){};

    private static SingleObject getInstance(){
        return instance;
    }
    public void showMessage(){
        System.out.println("Hi, How are you?");
    }
    public void showInformation(){
        System.out.println("This is my another information !!!");
    }

    public static void main(String[] args) {
        SingleObject instance = SingleObject.getInstance();
        instance.showMessage();
        instance.showInformation();
    }
}
