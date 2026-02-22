package TaskSmartphoneClass;

public class Main {
    static void main(String[] args) {
        Smartphone smartphone = new Smartphone("XIAOMI", OsType.Android);
        Smartphone smartphone1 = new Smartphone("XIAOMI", OsType.Android);
        Smartphone smartphone2 = new Smartphone("APPLE", OsType.IOS);

        System.out.println(smartphone.equals(smartphone1));
    }
}
