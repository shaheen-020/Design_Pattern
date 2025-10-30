package StrategyPattern;
interface IndustryStrategy{
    void sectors();
}
class Senior implements IndustryStrategy{
    private String name;
    private String post;
    public Senior(String name, String post){
        this.name = name;
        this.post = post;
    }
    @Override
    public void sectors(){
        System.out.println("Name of sector: " + name + " The post is: " + post);
    }
}
class Junior implements IndustryStrategy{
    private String name;
    private String post;
    public Junior(String name, String post){
        this.name = name;
        this.post = post;
    }
    @Override
    public void sectors(){
        System.out.println("Name of sector: " + name + " The post is: " + post);
    }
}
public class Industry {
    private IndustryStrategy industryStrategy;
    public Industry(IndustryStrategy industryStrategy){
        this.industryStrategy = industryStrategy;
    }
    public void showDetails(){
        industryStrategy.sectors();
    }
    

    public static void main(String[] args) {
      Industry industry1 = new Industry(new Senior("Company", "Manager"));
      industry1.showDetails();

      Industry industry2 = new Industry(new Junior("IT", "Waiter"));
      industry2.showDetails();
    }
}
