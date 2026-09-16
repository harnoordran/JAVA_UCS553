package food.service;


import food.model.FoodOrder;
import food.utility.OrderUtility;

public class OrderService{
    public void displayAllOrders(FoodOrder[] orders){

        for(FoodOrder order: orders){

            if(!OrderUtility.validateAmount(order.getAmount())){
                System.out.println("Invalid Amount");
                continue;
            }

            if(!OrderUtility.validateCustName(order.getName())){
                System.out.println("Invalid customer name");
                continue;
            }

            OrderUtility.generateSummary(order);
        }
    }

}