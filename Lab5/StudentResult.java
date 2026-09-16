
import java.util.Scanner;

class InvalidMarksException extends Exception {

    public InvalidMarksException(String message){

        super(message);
    }
}

public class StudentResult {
     
     public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        

        try{
            System.out.print("Enter number of subjects: ");
            int n = sc.nextInt();
            int total = 0;
            for(int i=0;i<n;i++){

                System.out.println("Enter marks for subject: " + (i+1) + ": ");

                int marks = sc.nextInt();

                if(marks < 0 || marks > 100){
                    throw new InvalidMarksException("Marks must be between 0 and 100!");
                }

                total += marks;
            }

            double percentage = (total) / n;


            char grade;

            if(percentage >= 90){
                grade = 'A';
            }

            else if(percentage >= 80){
                grade = 'B';
            }

            else if(percentage >= 70){
                grade = 'C';
            }

            else if(percentage >= 60){
                grade = 'D';
            }
            else{
                grade = 'E';
            }
            System.out.println("Total Marks: " + total); 
            System.out.println("Percentage: " + percentage + "%"); 
            System.out.println("Grade: " + grade);

        }

        catch(InvalidMarksException e){

            System.out.println("Error " + e.getMessage());

        }
        catch (Exception e) { System.out.println("Invalid input. Please enter numbers only."); } 
        sc.close();
        
     }
}