package Singleton_Pattern;

public class DatabaseConnection  {
    private static DatabaseConnection database = new DatabaseConnection();

    private DatabaseConnection(){
        System.out.println("Database connected successfully");
    };

    public static DatabaseConnection getDatabaseConnection(){
        return database;
    }
    public void execution(String query){
        System.out.println("Execution: " + query);
    }

    public static void main(String[] args) {
        DatabaseConnection db1 = DatabaseConnection.getDatabaseConnection();
        DatabaseConnection db2 = DatabaseConnection.getDatabaseConnection();
        
        db1.execution("SELECT * FROM users");
        db2.execution("UPDATE DATABASE IF THE TABLE NOT EXISTS ");
    }
}
