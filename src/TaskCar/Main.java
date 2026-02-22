package TaskCar;

public class Main {
    static void main(String[] args) {
        Car car = new Car("KIA", CarType.SUV);
        Car car1 = new Car("RENAULT", CarType.SEDAN);
        Car car2 = new Car("HYUNDAI", CarType.SEDAN);

        if (car.equals(car2)) System.out.println("Bu masin artiq movcuddur");
        else System.out.println("Elave oluna biler");
        System.out.println(car.getPlateNumber());

    }
}
