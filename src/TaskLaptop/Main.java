package TaskLaptop;

public class Main {
    static void main(String[] args) {
        Laptop laptop = new Laptop("lenovo","ideapad");
        Laptop laptop1 = new Laptop("HP","mmmm");
        Laptop laptop2 = new Laptop("Gateway","nnn");


        System.out.println(laptop1.equals(laptop));
        System.out.println(laptop.hashCode());
    }
}
