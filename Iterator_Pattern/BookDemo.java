package Iterator_Pattern;
interface Container{
    public Iterator getIterator();
}
interface Iterator{
    public boolean hasNext();
    public Object next();
}

class BookCollection implements Container{
    public String books[] = {"JavaScript", "Data Structure", "Algorithm", "Structured Programming"};

    public Iterator getIterator(){
        return new BookIterator();
    }
    private class BookIterator implements Iterator{
        int index;

        @Override
        public boolean hasNext(){
            if(index < books.length){
                return true;
            }
            return false;
        }

        @Override
        public Object next(){
            if(this.hasNext()){
                return books[index++];
            }
            return null; 
        }
    }
}
public class BookDemo {
    public static void main(String[] args) {
        BookCollection bookCollection = new BookCollection();

        for(Iterator iterator = bookCollection.getIterator(); iterator.hasNext();){
            String book = (String)iterator.next();
            System.out.println("Book: " + book);
        }
    }
}
