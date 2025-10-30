package StrategyPattern;
interface FileSystem{
    void open(String path);
}
class LocalFile implements FileSystem{
    @Override
    public void open(String path){
       System.out.println("Open File: " + path);
    }
}
class CloudFile implements FileSystem{
    @Override
    public void open(String path){
       System.out.println("Open File: " + path);
    }
}
public class FileManager {
    private FileSystem system;

    public FileManager(FileSystem system){
        this.system = system;
    }

    public void systemWork(String path){
       system.open(path);
    }

    public static void main(String[] args) {
        FileManager file = new FileManager(new LocalFile());
        file.systemWork("C:\\Users\\shahi\\Downloads\\sadp_lab_exam1");
        FileManager fileManager = new FileManager(new CloudFile());
        fileManager.systemWork("C:\\Users\\shahi\\Downloads\\ai_lab_test");
    }
}
