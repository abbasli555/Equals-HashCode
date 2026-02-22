package TaskSmartphoneClass;

import java.util.Objects;
import java.util.UUID;

public class Smartphone {
    private String imeiNumber;
    private String brand;
    private OsType osType;

    public Smartphone( String brand, OsType osType){
        this.imeiNumber = UUID.randomUUID().toString();
        this.brand = brand;
        this.osType = osType;
    }

    public String getImeiNumber(){
        return imeiNumber;
    }
    public String getBrand(){
        return brand;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) return false;

        Smartphone smartphone = (Smartphone) obj;

        return this.imeiNumber ==  smartphone.imeiNumber;
    }

    @Override
    public int hashCode(){
        return Objects.hashCode(imeiNumber);
    }
}

