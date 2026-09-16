package food.utility;

import food.model.FoodOrder;
import food.model.Discountable;

public class OrderUtility{

    public static boolean validateAmount(double amount){
        return amount >0;
    }

    public static boolean validateCustName(String name){
        return name != null && !name.trim().isEmpty();
    }

    public static void generateSummary(FoodOrder order){


        double bill = order.getAmount() + order.calculateDeliveryCharge() - order.applyDiscount();
            System.out.println("-----------------------------");

            System.out.println("Restaurant: " + FoodOrder.getRestName());

            System.out.println("Order ID: " + order.getOrderId());
            System.out.println("Customer Name: " + order.getName());

            System.out.println("Bill Amount: " + order.getAmount());

            System.out.println("Discount Applied: " + order.applyDiscount());

            System.out.println("Delivery Charge: " + order.calculateDeliveryCharge());
            System.out.println("Total Bill: " + bill);

            System.out.println("-----------------------------");


    }
}