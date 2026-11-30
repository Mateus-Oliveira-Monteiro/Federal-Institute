package Prototype;

public class Car extends Vehicle {
    private int topSpeed;
    protected Car(Car car) {
        super(car);
        this.topSpeed = car.topSpeed;
    }

    @Override
    public Vehicle clone() {
        return new Car(this);
    }
}
