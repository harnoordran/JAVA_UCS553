package library.service;

import library.model.LibraryResource;
import library.model.Printable;

public class ResourceService{

    public void displayResources(LibraryResource[] resources){

        for(LibraryResource resource : resources){

            if(resource instanceof library.model.Printable){

                library.model.Printable printable = (library.model.Printable) resource;

                printable.printDetails();
            }


        }


    }

    public double calculateTotalFine(LibraryResource[] resources, int[] overdueDays){

        double totalFine = 0.0;

            for (int i = 0; i < resources.length; i++) {
            totalFine += resources[i].calculateFine(overdueDays[i]);
        }

        return totalFine;
    }
}