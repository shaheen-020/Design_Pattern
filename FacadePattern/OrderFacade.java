package FacadePattern;
interface Service{
    void execute(String data);
}
class InventoryService implements Service{
    @Override
    public void execute(String data){
        System.out.println("Checking stock service for " + data);
    }
}
class PaymentService implements Service{
    @Override
    public void execute(String data){
        System.out.println("Processing payment service for " + data);
    }
} 
class ShippingService implements Service{
    @Override
    public void execute(String data){
        System.out.println("Arranging shipping for " + data);
    }
}
public class OrderFacade {
    private Service inService;
    private Service paService;
    private Service shiService;

    public OrderFacade(){
       inService = new InventoryService();
       paService = new PaymentService();
       shiService = new ShippingService(); 
    }

    public void showInventory(String data){
        inService.execute(data);
    }
    public void showPayment(String data){
        paService.execute(data);
    }
    public void showShaping(String data){
        shiService.execute(data);
    }

    public static void main(String[] args) {
        OrderFacade order = new OrderFacade();
        order.showInventory("Mobile Phone");
        order.showPayment("Credit Card");
        order.showShaping("Headphones");
    }
    
}
