package Composite_Pattern;

import java.util.ArrayList;
import java.util.List;

interface University {
    void study();
}

class Junior implements University {
    private int id;
    private String name;

    public Junior(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public void study() {
        System.out.println("ID: " + id + " || Name: " + name);
    }
}

class Senior implements University {
    private int id;
    private String name;

    public Senior(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public void study() {
        System.out.println("ID: " + id + " || Name: " + name);
    }
}

class Head implements University {
    private String post;
    private String name;
    private List<University> students;

    public Head(String post, String name) {
        this.post = post;
        this.name = name;
        students = new ArrayList<>();
    }

    public void addMembers(University university) {
        students.add(university);
    }

    public void removeMembers(University university) {
        students.remove(university);
    }

    @Override
    public void study() {
        System.out.println("Post: " + post + " || Name: " + name);
        System.out.println("Students: ");
        for (University u : students) {
            u.study();
        }
    }
}

public class Student {
    public static void main(String[] args) {
        Junior junior1 = new Junior(12, "Dhiraj");
        Junior junior2 = new Junior(21, "Tamanna");

        Senior senior1 = new Senior(20, "Shaheen");

        Head head = new Head("Head", "Fuad Ahmed");
        head.addMembers(junior1);
        head.addMembers(junior2);
        head.addMembers(senior1);

        Head mHead = new Head("Deaan", "Nazrul Islam");
        mHead.addMembers(head);

        mHead.study();
    }
}
