package StrategyPattern;
interface StateStrategy {
    void handle(String email, String password);
}
class LoggedIn implements StateStrategy{
    @Override
    public void handle(String email, String password){
        if(!email.contains("@")){
            throw new IllegalArgumentException("Email must contains @.");
        }
        else{
            System.out.println("User, " + email + " is created successfully with correct password " + password);
        }
    }
}
class LoggedOut implements StateStrategy{
    @Override
    public void handle(String email, String password){
        if(!email.contains("@")){
            throw new IllegalArgumentException("Email must contains @.");
        }
        else{
            System.out.println("User logged out by " + email + " and " + password);
        }
    }
}
public class AppStateManager {
    private StateStrategy strategy;
    
    public AppStateManager(StateStrategy strategy) {
        this.strategy = strategy;
    }
    public void print(String email, String password){
        strategy.handle(email, password);
    }

    public static void main(String[] args) {
        AppStateManager manager = new AppStateManager(new LoggedIn());
        manager.print("rashid@gmail.com", "2022!");

        AppStateManager stateManager = new AppStateManager(new LoggedOut());
        stateManager.print("shaheen@gmail.com", "ester@in");
    }
}
