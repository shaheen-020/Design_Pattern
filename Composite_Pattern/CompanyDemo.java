package Composite_Pattern;
import java.util.ArrayList;
import java.util.List;
interface EmployeeComponent {
    void showDetails();
}

class Developer implements EmployeeComponent {
    private String name;
    private String position;

    public Developer(String name, String position) {
        this.name = name;
        this.position = position;
    }

    @Override
    public void showDetails() {
        System.out.println("Developer: " + name + " || Position: " + position);
    }
}

class Designer implements EmployeeComponent {
    private String name;
    private String position;

    public Designer(String name, String position) {
        this.name = name;
        this.position = position;
    }

    @Override
    public void showDetails() {
        System.out.println("Designer: " + name + " || Position: " + position);
    }
}

class Manager implements EmployeeComponent {
    private String name;
    private String department;
    private List<EmployeeComponent> teamMembers;

    public Manager(String name, String department) {
        this.name = name;
        this.department = department;
        teamMembers = new ArrayList<>();
    }

    public void addEmployee(EmployeeComponent employee) {
        teamMembers.add(employee);
    }

    public void removeEmployee(EmployeeComponent employee) {
        teamMembers.remove(employee);
    }

    @Override
    public void showDetails() {
        System.out.println("Manager: " + name + " || Department: " + department);
        System.out.println("Team members: ");
        for (EmployeeComponent e : teamMembers) {
            e.showDetails();
        }
    }

}

public class CompanyDemo {
    public static void main(String[] args) {
        Developer developer1 = new Developer("Alice", "Fronted Developer");
        Developer developer2 = new Developer("Bob", "Backend Developer");
        
        Designer designer1 = new Designer("Charlie", "UI/UX Designer");

        Manager manager1 = new Manager("David", "IT Department");
        manager1.addEmployee(developer1);
        manager1.addEmployee(developer2);
        manager1.addEmployee(designer1);

        Manager gManager = new Manager("Shaheen", "General Management");
        gManager.addEmployee(manager1);

        gManager.showDetails();
    }

}
