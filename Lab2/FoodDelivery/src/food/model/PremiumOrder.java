package food.model;

public class PremiumOrder extends
FoodOrder implements Discountable{

    public PremiumOrder(int orderID, String custName, double amount){
        super(orderID, custName, amount);
    }

    @Override
    public double calculateDeliveryCharge(){
        return 80;
    }

    @Override
    public double applyDiscount(){
        return getAmount() * 0.15;
    }
}