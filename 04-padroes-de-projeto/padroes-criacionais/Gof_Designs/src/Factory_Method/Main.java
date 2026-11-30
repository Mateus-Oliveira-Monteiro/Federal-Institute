package Factory_Method;

public class Main {
    public static void main(String[] args){
        Restaurant beefResto = new BeefBurguerRestaurant();
        Burger beefBurger = beefResto.orderBurger();

        Restaurant veggieResto = new VeggieBurgerRestaurant();
        Burger veggieburger = veggieResto.orderBurger();
    }
}
