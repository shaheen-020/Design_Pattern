package Iterator_Pattern;


interface Container{
    public Iterator getIterator();
}
interface Iterator{
    public boolean hasNext();
    public Object next();
}
class Student{
    private String name;
    private int id;
    public Student(String name, int id){
        this.name = name;
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }
}
class StudentRecord implements Container{
    public Student students[] = {
        new Student("Shaheen", 20),
        new Student("Tahmid", 39),
        new Student("Sadman", 13)
    };
    
    public Iterator getIterator(){
        return new StudentIterator();
    }
    private class StudentIterator implements Iterator{
        int index = 0;

        @Override 
        public boolean hasNext(){
            return index < students.length;
        }
        @Override 
        public Object next(){
            if(this.hasNext()){
                return students[index++];
            }
            return null;
        }
    }
}
public class StudentDemo {
    public static void main(String[] args) {
        StudentRecord studentRecord = new StudentRecord();
        for(Iterator iterator = studentRecord.getIterator(); iterator.hasNext();){
            Student student = (Student)iterator.next();
            System.out.println("Student's ID: " + student.getId() + " || Student's Name: " + student.getName());
        }
    }
}
