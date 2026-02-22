package TaskEmployee;

public class Main {
    static void main(String[] args) {
        Employee employee = new Employee(1,"ALI",Deraptment.IT);
        Employee employee1 = new Employee(1,"ABKAR",Deraptment.HR);
        Employee employee2 = new Employee(2,"VALI", Deraptment.FINANCE);

        System.out.println(employee.equals(employee1));
    }
}
