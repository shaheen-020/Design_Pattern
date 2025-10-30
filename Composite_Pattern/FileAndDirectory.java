package Composite_Pattern;
import java.util.ArrayList;
import java.util.List;
interface FileSystemComponent {
    void displayDetails();
}

class File implements FileSystemComponent {
    private String name;
    private static int count = 0;
    public File(String name) {
        if(name == null || name.trim().isEmpty() || name.equalsIgnoreCase("untitled")){
            count++;
            this.name = "untitled" + count;
        }
        else{
            this.name = name;
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("File: " + name);
    }
}

class Directory implements FileSystemComponent {
    private String name;
    private List<FileSystemComponent> children;

    public Directory(String name) {
        this.name = name;
        children = new ArrayList<>();
    }

    public void addComponent(FileSystemComponent component) {
        children.add(component);
    }

    public void removeComponent(FileSystemComponent component) {
        children.remove(component);
    }

    @Override
    public void displayDetails() {
        System.out.println("Directory: " + name);
        for (FileSystemComponent component : children) {
            component.displayDetails();
        }
    }
}

public class FileAndDirectory {
    public static void main(String[] args) {
        File file1 = new File("Document.txt");
        File file2 = new File(null);
        File file3 = new File(null);

        Directory directory1 = new Directory("Documents");
        directory1.addComponent(file1);
        directory1.addComponent(file3);
        
        Directory directory2 = new Directory("Pictures");
        directory2.addComponent(file2);
        directory2.removeComponent(directory1);

        Directory rooDirectory = new Directory("Root directory");
        rooDirectory.addComponent(directory1);
        rooDirectory.addComponent(directory2);

        rooDirectory.displayDetails();
    }
}
