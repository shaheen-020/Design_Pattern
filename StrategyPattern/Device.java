package StrategyPattern;

interface PowerStrategy {
    void on();
    void off();
}

class FanPower implements PowerStrategy{
    @Override
    public void on(){
        System.out.println("Fan is now ON.");
    }
    @Override
    public void off(){
      System.out.println("Fan is now OFF.");
    }
}

class LightPower implements PowerStrategy{
    @Override
    public void on(){
        System.out.println("Light is now ON.");
    }
    @Override
    public void off(){
      System.out.println("Light is now OFF.");
    }
}

class AirConditionPower implements PowerStrategy{
    @Override
    public void on(){
        System.out.println("Air Condition is now ON.");
    }
    @Override
    public void off(){
      System.out.println("Air Condition is now OFF.");
    }
}
public class Device {
    private PowerStrategy powerStrategy;

    public Device(PowerStrategy powerStrategy){
        this.powerStrategy = powerStrategy;
    }
    public void execution(){
        powerStrategy.on();
        powerStrategy.off();
    }

    // main function 

    public static void main(String[] args) {
        Device device1 = new Device(new FanPower());
        device1.execution();
        
        Device device2 = new Device(new LightPower());
        device2.execution();

        Device device3 = new Device(new AirConditionPower());
        device3.execution();
    }
}
