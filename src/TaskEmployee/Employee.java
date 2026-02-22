package TaskEmployee;

public class Employee {
    private int employeeld;
    private String name;
    private Deraptment department;

    public Employee(int employeeld, String name, Deraptment department){
        this.employeeld = employeeld;
        this.name = name;
        this.department = department;
    }

    public void setName(){
        this.name = name;
    }
    public void setEmployeeld(){
        this.employeeld = employeeld;
    }

    public int getEmployeeld(){
        return employeeld;
    }
    public String getName(){
        return name;
    }

    public boolean equals(Object obj){
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) return false;

        Employee employee = (Employee) obj;

        return this.employeeld == employee.employeeld;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
