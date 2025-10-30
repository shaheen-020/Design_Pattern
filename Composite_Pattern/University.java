package Composite_Pattern;

import java.util.ArrayList;
import java.util.List;

interface UniversityComponent {
    void showInformation();
}

class Teacher implements UniversityComponent {
    private String name;
    private String position;
    private double salary;

    public Teacher(String name, String position, double salary) {
        this.name = name;
        this.position = position;
        this.salary = salary;
    }

    @Override
    public void showInformation() {
        System.out.println("Name of Faculty: " + name + " || Position: " + position + " || Salary: " + salary);
    }
}

class AssistantTeacher implements UniversityComponent {
    private String name;
    private String position;
    private double salary;

    public AssistantTeacher(String name, String position, double salary) {
        this.name = name;
        this.position = position;
        this.salary = salary;
    }

    @Override
    public void showInformation() {
        System.out
                .println("Name of Assistant Teacher: " + name + " || Position: " + position + " || Salary: " + salary);
    }
}

class Head implements UniversityComponent {
    private String name;
    private String depart;
    private double salary;
    private List<UniversityComponent> facultyMembers;

    public Head(String name, String depart, double salary) {
        this.name = name;
        this.depart = depart;
        this.salary = salary;
        facultyMembers = new ArrayList<>();
    }
    public void addTeacher(UniversityComponent teacher) {
        facultyMembers.add(teacher);
    }

    public void removeTeacher(UniversityComponent teacher) {
        facultyMembers.remove(teacher);
    }
    @Override
    public void showInformation(){
        System.out
            .println("Name of Head: " + name + " || Department: " + depart + " || Salary: " + salary);
        System.out.println("Faculty members: ");
        for(UniversityComponent u : facultyMembers){
            u.showInformation();
        }
    }
}

public class University {
    public static void main(String[] args) {
        Teacher teacher1 = new Teacher("Wadia Iqbal", "Senior Teacher", 45000.00);
        Teacher teacher2 = new Teacher("Nahid Chowdhury", "Senior Teacher", 50000.00);
        AssistantTeacher aTeacher1 = new AssistantTeacher("Nazia Sultana", "Assistant Teacher", 600000.00);

        Head head = new Head("Fuad Ahmed", "SWE", 85000.00);
        head.addTeacher(teacher1);
        head.addTeacher(teacher2);
        head.addTeacher(aTeacher1);

        Head mHead = new Head("Nazrul Islam", "SWE", 94000.00);
        mHead.addTeacher(head);

        mHead.showInformation();
    }
}
