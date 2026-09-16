package food.model;

public abstract class FoodOrder implements Discountable{

    private int orderId;
    private String customerName;
    private double amount;

    private static String restaurantName ="Indian Taste";

    private static int totalOrders = 0;

    public FoodOrder(int orderId, String custName, double amt){
        this.orderId = orderId;
        this.customerName = custName;
        this.amount = amt;

        totalOrders++;
    }

    public int getOrderId(){

        return orderId;
    }

    public String getName(){
        return customerName;
    }

    public double getAmount(){
        return amount;
    }

    public void setOrderId(int orderId){
        this.orderId = orderId;
    }
    public void setCustName(String name){
        this.customerName = name;
    }
    public void setAmount(double amt){
        this.amount = amt;
    }

    public static String getRestName(){
        return restaurantName;
    }
    

    public static void displayTotalOrders(){
        System.out.println("Total Orders: " + totalOrders);
    }

    public abstract double calculateDeliveryCharge();
}
