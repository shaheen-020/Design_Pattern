package StrategyPattern;
interface IStrategy{
    int  doOperation(int a, int b);
}

class operationAdd implements IStrategy{
    @Override
    public int doOperation(int a, int b){
        return a + b;
    }
}

class operationSubtract implements IStrategy{
    @Override
    public int doOperation(int a, int b){
        return a - b;
    }
}
public class Context {
    private IStrategy strategy;

    public Context(IStrategy strategy){
        this.strategy = strategy;
    }

    public int executeStrategy(int a, int b){
        return strategy.doOperation(a, b);
    }

    // main function

    public static void main(String[] args) {
        Context context = new Context(new operationAdd());
        Context con1 = new Context(new operationSubtract());
        System.out.println(context.executeStrategy(5, 3));
        System.out.println(con1.executeStrategy(5, 3));
    }
}
