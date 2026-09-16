package library.model;


public class DigitalResource extends LibraryResource implements Printable{

    public DigitalResource(int resourceId, String title, String Author){
        super(resourceId, title, Author);
    }

    @Override
    public void printDetails() {

    
System.out.println("--------------------------------------------------");
        System.out.println("Digital Resource ID: " + getResourceId());
        System.out.println("Digital Resource Title: " + getTitle());
        System.out.println("Digital Resource Author: " + getAuthor());
        System.out.println("Library Name: " + getLibraryName());
        System.out.println("--------------------------------------------------");
        System.out.println();
    }
    @Override
    public double calculateFine(int overdueDays) {
        return (overdueDays * 2.0);
        
    }

}