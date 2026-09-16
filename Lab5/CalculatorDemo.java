import java.util.Scanner;
import java.util.InputMismatchException;
public class CalculatorDemo {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in); 

        try{
            System.out.println("Enter two numbers: ");
            int a = sc.nextInt();
            int b = sc.nextInt();

            System.out.println("Enter the operation: ");
            String operation = sc.next();


            switch(operation){
                case "+":

                    System.out.println("Addition: " + (a+b));
                    break;

                case "-":
                    System.out.println("Subtraction: " + (a-b));
                    break;
                case "*":
                    System.out.println("Multiplication: " + (a*b));
                    break;

                case "/":

                    if (b==0){
                        throw new ArithmeticException("Division by zero is not allowed");
                    }
                default:
                    throw new Exception("Invalid operation");
            }    

        }

        catch(ArithmeticException e){
            System.out.println("Arithmetic Exception: " + e.getMessage());
        }
        catch(InputMismatchException e){
            System.out.println("Input Mismatch Exception: " + e.getMessage());
        }
        catch(Exception e){
            System.out.println("Exception: " + e.getMessage());
        }
        

        

        


        





    }
}