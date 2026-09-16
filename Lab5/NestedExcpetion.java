
public class NestedException {

    public static void main(String[] args){

        try{
            System.out.println("Outer try block");
            try{
                int[] arr = {1,2,3};
                System.out.println(arr[5]);
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println("Array Out of Bounds" + e.getMessage());
                
            }

            int a = 10/0;
        }

        catch(Exception e){
            System.out.println("Arithmetic Exception" + e.getMessage());
        }
    }
}
