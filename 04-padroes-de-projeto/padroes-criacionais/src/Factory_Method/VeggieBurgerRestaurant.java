package Factory_Method;

public class VeggieBurgerRestaurant extends Restaurant{
    public Burger createBurger() {
        return new VeggieBurger();
    }
}
