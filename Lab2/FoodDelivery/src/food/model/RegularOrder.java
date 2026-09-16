package food.model;

public class RegularOrder extends FoodOrder implements Discountable{


    public RegularOrder(int orderID, String custName, double amount){
        super(orderID, custName, amount);
    }
    @Override
    public double calculateDeliveryCharge(){
        return 80;
    }

    @Override public double applyDiscount(){
        return getAmount() * 0.10;
    }

}