package StrategyPattern;

interface MoveStrategy {
    void move();
}

class Walk implements MoveStrategy {
    @Override
    public void move() {
        System.out.println("Robot is walking now.");
    }
}

class Fly implements MoveStrategy {
    @Override
    public void move() {
        System.out.println("Robot is flying now.");
    }
}

class Swim implements MoveStrategy {
    @Override
    public void move() {
        System.out.println("Robot is swimming now.");
    }
}

public class StrategyRobotDemo {
    private MoveStrategy moveStrategy;

    public StrategyRobotDemo(MoveStrategy moveStrategy) {
        this.moveStrategy = moveStrategy;
    }

    public void show() {
        moveStrategy.move();
    }

    public static void main(String[] args) {
        StrategyRobotDemo demo1 = new StrategyRobotDemo(new Walk());
        demo1.show();

        StrategyRobotDemo demo2 = new StrategyRobotDemo(new Fly());
        demo2.show();
        
        StrategyRobotDemo demo3 = new StrategyRobotDemo(new Swim());
        demo3.show();
    }
}
