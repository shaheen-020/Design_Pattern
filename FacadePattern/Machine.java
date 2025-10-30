package FacadePattern;
interface MachineFacade{
    void work(String done, double hours);
}
class AirCondition implements MachineFacade{
    @Override
    public void work(String done, double hours){
        System.out.println(done + " is complete" + " within " + hours + " hours");
    }
}
class Garments implements MachineFacade{
    @Override
    public void work(String done, double hours){
        System.out.println(done + " is complete" + " within " + hours + " hours");
    }
}
public class Machine {
    private MachineFacade airCondition;
    private MachineFacade garments;

    public Machine(){
        airCondition = new AirCondition();
        garments = new Garments();
    }

    public void showAir(){
        airCondition.work("Work", 2.5);
    }
    public void showGarments(){
       garments.work("Works", 5.6);
    }

    public static void main(String[] args) {
        Machine machine = new Machine();
        machine.showAir();
        machine.showGarments();
    }
}
