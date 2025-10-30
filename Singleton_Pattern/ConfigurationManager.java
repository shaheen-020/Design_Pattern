package Singleton_Pattern;
public class ConfigurationManager {
    private static ConfigurationManager configInstance = new ConfigurationManager();

    private String appName;
    private String dbURL;
    private ConfigurationManager(){};

    public static ConfigurationManager gConfigurationManager(){
        return configInstance;
    }

    public void showInformation(String appName, String dbURL){
        System.out.println("App name: " + appName);
        System.out.println("Database URL: " + dbURL);
    }
    public void setName(String appName){
        this.appName = appName;
    }
    public void setDb(String dbURL){
        this.dbURL = dbURL;
    }
    public static void main(String[] args) {
        ConfigurationManager dManager1 = ConfigurationManager.gConfigurationManager();
        dManager1.showInformation("myApp", "https://chatgpt.com/c/68fafa1b-78bc-8320-bc3b-08fe24fc0db9");
        dManager1.setName("LocalApp");

        ConfigurationManager dManager2 = ConfigurationManager.gConfigurationManager();
        dManager2.showInformation("LocalApp", "https://chatgpt.com/c/68fafa1b-78bc-8320-bc3b-08fe24fc0db9");
    }
}
