package FacadePattern;

interface ComputerPart {
    void start();
}

class CPU implements ComputerPart{
    @Override
    public void start(){
        System.out.println("CPU is starting.....");
    }
}

class Memory implements ComputerPart{
    @Override
    public void start(){
        System.out.println("Memory is loading.....");
    }
}

class HardDrive implements ComputerPart{
    @Override
    public void start(){
        System.out.println("Hard Drive is reading boot data.....");
    }
}
public class ComputerStart {
    private ComputerPart cpu;
    private ComputerPart memory;
    private ComputerPart hardDrive;

    public ComputerStart(){
        cpu = new CPU();
        memory = new Memory();
        hardDrive = new HardDrive();
    }

    public void startComputer(){
        System.out.println("The computer is starting now !!!");
        cpu.start();
        memory.start();
        hardDrive.start();
        System.out.println("The computer running successfully !!!");
    }

    public static void main(String[] args) {
        ComputerStart computer = new ComputerStart();
        computer.startComputer();
    }
}
