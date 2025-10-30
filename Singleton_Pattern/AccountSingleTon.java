package Singleton_Pattern;
public class AccountSingleTon {
    private static AccountSingleTon  accountSingleTon = new AccountSingleTon();
    
    private double balance;
    private int acNo;
    private String accountName;
    private AccountSingleTon(){System.out.println("Account name, number, balance");};
    
    public static AccountSingleTon getAccountSingleTon(){
        return accountSingleTon;
    }
    public void showMessage(String accountName, double balance){
        System.out.println("Account name: " + accountName + ", " + "Balance remained: " + balance);
    }
    public void showInformation(String accountName, int acNo, double balance){
        if(acNo < 0){
            System.out.println("Not Found");
        }
        else{
            System.out.println("Account number: " + acNo);
            System.out.println("Account name: " + accountName);
            System.out.println("Balance remained: " + balance);
        }
    }

    public static void main(String[] args) {
        AccountSingleTon accountSingleTon = AccountSingleTon.getAccountSingleTon();
        accountSingleTon.showMessage("NRB Bank", 4555.56);
        accountSingleTon.showInformation("Islamic Bank", 1233400756, 12500.555);
    }
}
