package library.main;

import library.model.Book;
import library.model.DigitalResource;
import library.service.ResourceService;
import library.utility.Utility;
import library.model.LibraryResource;


class Main {

    public static void main(String[] args){

        Book b1 = new Book(
                101,
                "Harry Potter",
                "J.K. Rowling"
                
        );

        Book b2 = new Book(
                102,
                "The Alchemist",
                "Paulo Coelho"
                
        );
        Book b3 = new Book(
                103,
                "Clean Code",
                "Robert Martin"
                
        );

        DigitalResource d1 = new DigitalResource(
                104,
                "Java Programming",
                "James Gosling"
                
        );
        DigitalResource d2 = new DigitalResource(
                105,
                "Data Structures",
                "Mark Allen"
                
        );

        LibraryResource[] resources = {
                b1, b2, b3, d1, d2
        };


        int[] overdueDaysArray = {5, 3, 7, 2, 4};

        for (LibraryResource resource : resources) {
            
            if(!Utility.validateResourceId(resource.getResourceId())){
                System.out.println("Invalid Resource ID: " + resource.getResourceId());
                return;
            }

            
        }

        for(int overdueDays: overdueDaysArray){

            if(!Utility.validateFineDays(overdueDays)){
                System.out.println("Invalid Overdue Days: " + overdueDays);
                return;
            }
        }

        ResourceService services = new ResourceService();

        services.displayResources(resources);

        double totalFine = services.calculateTotalFine(resources, overdueDaysArray);

        System.out.println("Total Fine: " + totalFine);
        LibraryResource.displayTotalResources();



    }

}