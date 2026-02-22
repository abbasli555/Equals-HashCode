package TaskLaptop;

import java.util.Objects;
import java.util.UUID;

public class Laptop {
    private String seriaNumber;
    private String brand;
    private String model;

    public Laptop(String brand, String model){
        this.seriaNumber = UUID.randomUUID().toString();
        this.brand = brand;
        this.model = model;
    }

    public String getSeriaNumber(){
        return seriaNumber;
    }
    public String getBrand(){
        return brand;
    }
    public String getModel(){
        return model;
    }
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) return false;

        Laptop laptop = (Laptop) obj;

        return this.seriaNumber == laptop.seriaNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(seriaNumber);
    }
}
