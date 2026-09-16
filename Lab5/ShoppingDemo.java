import java.util.Scanner;
class ApplicationException extends Exception{

    public ApplicationException(String msg){
        super(msg);
    }
}

class ProductException extends ApplicationException {

    public ProductException(String message) {
        super(message);
    }
}
class ProductNotFoundException extends ProductException {

    public ProductNotFoundException(String message) {
        super(message);
    }
}
class OutOfStockException extends ProductException {

    public OutOfStockException(String message) {
        super(message);
    }
}
class PaymentException extends ApplicationException {

    public PaymentException(String message) {
        super(message);
    }
}
class InvalidPaymentException extends PaymentException {

    public InvalidPaymentException(String message) {
        super(message);
    }
}
class InsufficientFundsException extends PaymentException {

    public InsufficientFundsException(String message) {
        super(message);
    }
}
class OrderException extends ApplicationException {

    public OrderException(String message) {
        super(message);
    }
}
class EmptyCartException extends OrderException {

    public EmptyCartException(String message) {
        super(message);
    }
}

class ShoppingCart{
    String[] products = {"Laptop", "Mouse", "Keyboard"};
    double[] prices = {60000, 1000, 2000};
    int[] stock = {2, 5, 3};

    String[] cart = new String[10];
    int cartCount = 0;


    public void searchProduct(String name) throws ProductNotFoundException{

        for(int i=0;i<products.length;i++){

            if(!products[i].equals(name)){
                throw new ProductNotFoundException(
                "Product " + name + " not found."
        ); 
            }

            System.out.println("Product Found!");
                System.out.println("Name: " + products[i]);
                System.out.println("Price: Rs." + prices[i]);
                System.out.println("Stock: " + stock[i]);

                return;

            
        }

    }

    public void addProduct(String name) throws ProductNotFoundException, OutOfStockException{
        for (int i = 0; i < products.length; i++) {

            if (products[i].equals(name)) {

                if (stock[i] <= 0) {

                    throw new OutOfStockException(
                            name + " is out of stock."
                    );
                }

                cart[cartCount] = name;
                cartCount++;

                System.out.println(name + " added to cart.");

                return;
            }
        }
        throw new ProductNotFoundException(
                "Product " + name + " not found."
        );


    }

    public void RemoveProduct(String name) throws ProductNotFoundException{

        for(int i=0;i<products.length;i++){

            if(cart[i].equals(name)){

                for(int j=i;j<cartCount-1;j++){

                    cart[j] = cart[j+1];
                }
                cartCount--;

                System.out.println(name + " removed from cart.");

                return;


            }
        }
        throw new ProductNotFoundException(
                name + " is not in the cart."
        );
    }

    public double calculateTotal(){
double total = 0;

        for (int i = 0; i < cartCount; i++) {

            for (int j = 0; j < products.length; j++) {

                if (products[j].equals(cart[i])) {

                    total = total + prices[j];
                }
            }
        }

        return total;

    }

    public void displayCart() throws EmptyCartException{
        if (cartCount == 0) {

                    throw new EmptyCartException(
                            "Cart is empty."
                    );
                }
System.out.println("\n----- CART -----");

        for (int i = 0; i < cartCount; i++) {

            System.out.println(cart[i]);
        }


        System.out.println("Total = Rs." + calculateTotal());
        


    }

    public void makePayment(String paymentMethod, double money)
            throws EmptyCartException,
                   InvalidPaymentException,
                   InsufficientFundsException {

        // Check empty cart
        if (cartCount == 0) {

            throw new EmptyCartException(
                    "Cannot make payment. Cart is empty."
            );
        }


        // Check payment method
        if (!paymentMethod.equals("UPI") &&
            !paymentMethod.equals("CARD") &&
            !paymentMethod.equals("CASH")) {

            throw new InvalidPaymentException(
                    "Invalid payment method."
            );
        }


        // Calculate total
        double total = calculateTotal();


        // Check money
        if (money < total) {

            throw new InsufficientFundsException(
                    "Insufficient funds. Required: Rs."
                    + total
            );
        }


        System.out.println("Payment successful!");
        System.out.println("Amount paid: Rs." + total);
        System.out.println("Order placed successfully!");

        cartCount = 0;
    }
}


public class ShoppingDemo{

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        ShoppingCart obj = new ShoppingCart();

        try{
            obj.searchProduct("Laptop");

            // obj.addProduct("Laptop");
            obj.addProduct("Mouse");

            // Display cart
            obj.displayCart();

            // Payment
            obj.makePayment("UPI", 70000);
        }
    catch (ProductNotFoundException e) {

            System.out.println(
                    "Product Error: " + e.getMessage()
            );
        }

        catch (OutOfStockException e) {

            System.out.println(
                    "Stock Error: " + e.getMessage()
            );
        }

        catch (InvalidPaymentException e) {

            System.out.println(
                    "Payment Error: " + e.getMessage()
            );
        }

        catch (InsufficientFundsException e) {

            System.out.println(
                    "Payment Error: " + e.getMessage()
            );
        }
        catch (EmptyCartException e) {

            System.out.println(
                    "Order Error: " + e.getMessage()
            );
        }
        sc.close();
    }

}
