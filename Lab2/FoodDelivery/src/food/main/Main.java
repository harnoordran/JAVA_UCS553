package food.main;

import food.model.FoodOrder;
import food.model.RegularOrder;
import food.model.PremiumOrder;
import food.service.OrderService;

public class Main{

    public static void main(String[] args){
        FoodOrder[] orders = new FoodOrder[6];

        orders[0] = new RegularOrder(101, "Harnoor", 500);

        orders[1] = new PremiumOrder(102, "Simran", 1200);

        orders[2] = new RegularOrder(103, "Aman", 800);

        orders[3] = new PremiumOrder(104, "Karan", 1500);

        orders[4] = new RegularOrder(105, "Navya", 700);

        orders[5] = new PremiumOrder(106, "Riya", 2000);
    

        OrderService service = new OrderService();


        service.displayAllOrders(orders);


        FoodOrder.displayTotalOrders();
}}