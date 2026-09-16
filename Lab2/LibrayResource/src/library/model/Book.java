package library.model;


public class Book extends LibraryResource implements Printable{

    public Book(int resourceId, String title, String Author){
        super(resourceId, title, Author);
    }

    @Override
    public void printDetails() {

    System.out.println("--------------------------------------------------");

        System.out.println("Book ID: " + getResourceId());
        System.out.println("Book Title: " + getTitle());
        System.out.println("Book Author: " + getAuthor());
        System.out.println("Library Name: " + getLibraryName());
        System.out.println("--------------------------------------------------");
        System.out.println();
    }
    @Override
    public double calculateFine(int overdueDays) {
        return (overdueDays * 5.0);
        
    }

}