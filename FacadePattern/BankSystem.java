package FacadePattern;

interface BankService{
    void process(int id, String info, String address);
}

class CustomerService implements BankService{
    @Override
    public void process(int id, String info, String address){
        System.out.println("You must have unique details first !!");
        System.out.println("ID: " + id + ", Information: " + info + ", Address: " + address);
    }
}
class DocumentCheck implements BankService{
    @Override
    public void process(int id, String info, String address){
        System.out.println("ID: " + id + ", Information: " + info + ", Address: " + address);
    }
}
class AccountCreation implements BankService{
    @Override
    public void process(int id, String info, String address){
        System.out.println("ID: " + id + ", Information: " + info + ", Address: " + address);
    }
}
public class BankSystem{
    private BankService customer;
    private BankService document;
    private BankService account;

    public BankSystem(){
        customer = new CustomerService();
        document = new DocumentCheck();
        account = new AccountCreation();
    }

    public void showDetails(int id, String info, String address){
        customer.process(id, info, address);
        document.process(id, info, address);
        account.process(id, info, address);
    }

    // main function
    public static void main(String[] args) {
        BankSystem bank = new BankSystem();
        bank.showDetails(1, " Higher educated ", " Dhaka");
        bank.showDetails(2, " Low educated ", " Sylhet");
    }
}
