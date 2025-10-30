package Singleton_Pattern;
public class Phone {
    private static Phone phone = new Phone();

    private  Phone(){
       System.out.println("Phone brand shop!!");
    }
    public static Phone getPhone(){
        return phone;
    }

    public void show(){
        System.out.println("Show the update version!!");
    }

    public static void main(String[] args) {
        Phone phone = Phone.getPhone();
        phone.show();
    }
}
