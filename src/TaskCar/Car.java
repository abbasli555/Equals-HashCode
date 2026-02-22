package TaskCar;

import java.util.UUID;

public class Car {
    private String plateNumber;
    private String brand;
    private CarType carType;

    public Car(String brand, CarType carType) {
        this.plateNumber = UUID.randomUUID().toString();
        this.brand = brand;
        this.carType = carType;
    }

    public void setPlateNumber() {
        this.plateNumber = plateNumber;
    }

    public void setBrand() {
        this.brand = brand;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getBrand() {
        return brand;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Car car = (Car) obj;
        return this.plateNumber == car.plateNumber;
    }


}
