package library.model;

public abstract class LibraryResource{
    
    private int resourceId;
    private String title;

    private String Author;

    private static String LibraryName = "Reading Dynasty";
    private static int counter = 0;

    public LibraryResource(int resourceId, String title, String Author){
        this.resourceId = resourceId;
        this.title = title;
        this.Author = Author;
        counter++;
    }

    public abstract double calculateFine(int overdueDays);

    public void setResourceId(int resourceId){
        this.resourceId = resourceId;
    }

    public int getResourceId(){
        return resourceId;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public String getTitle(){
        return title;
    }

    public void setAuthor(String Author){
        this.Author = Author;
    }

    public String getAuthor(){
        return Author;
    }

    public static void setLibraryName(String LibraryName){
        LibraryResource.LibraryName = LibraryName;
    }
    public static String getLibraryName(){
        return LibraryName;
    }    

    public static void displayTotalResources(){
        System.out.println("Total Resources: " + counter);
    }
}

