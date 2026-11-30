package Builder;

public class Main {
    public static void main(String[]args){
        CarBuilder builder = new CarBuilder();
        builder.id(12).brand("Masseratti").model("model_x").color("yellow");
        Car car = builder.build();
        System.out.println(car.toString());

        builder.id(4).color("blue").model("model y").brand("BMW");
        Car car2 = builder.build();
        System.out.println(car2.toString());
    }
}

