package Factory_Method;

public class BeefBurguerRestaurant extends Restaurant{
    public Burger createBurger() {
        return new BeefBurger();
    }
}
