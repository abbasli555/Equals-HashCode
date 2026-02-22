package TaskStudent;

public class Main {
    static void main(String[] args) {
        Student student = new Student(1,"Ali", Grade.A);
        Student student1 = new Student(1, "Abbas", Grade.B);
        Student student2 = new Student(2,"AKbar", Grade.E);

        System.out.println(student.equals(student1));
        System.out.println(student.equals(student2));
    }
}