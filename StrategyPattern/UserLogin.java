package StrategyPattern;
interface LoginStrategy {
    void login(String name, String email);
}

class EmailLogin implements LoginStrategy{
    @Override
    public void login(String name, String email){
        System.out.println("Logged in using Username and Email with " + name + " and " + email);
    }
}

class GoogleLogin implements LoginStrategy{
    @Override
    public void login(String name, String email){
        System.out.println("Logged in using Username and Google with " + name + " and " + email);
    }
}

class FacebookLogin implements LoginStrategy{
    @Override
    public void login(String name, String email){
        System.out.println("Logged in Facebook using Username and Google with " + name + " and " + email);
    }
}
public class UserLogin {
    private LoginStrategy loginStrategy;

    public UserLogin(LoginStrategy loginStrategy){
        this.loginStrategy = loginStrategy;
    }

    public void Logged(String name, String email){
        loginStrategy.login(name, email);
    }

    /* main function */
    public static void main(String[] args) {
        UserLogin uLogin1 = new UserLogin(new EmailLogin());
        uLogin1.Logged("Shaheen38", "shaheen@gmail.com");

        UserLogin uLogin2 = new UserLogin(new GoogleLogin());
        uLogin2.Logged("Rashid20", "rashid@gmail.com");

        UserLogin uLogin3 = new UserLogin(new FacebookLogin());
        uLogin3.Logged("Coder90", "coder@gmail.com");
    }
}
