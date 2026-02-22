package TaskStudent;

public class Student {
    private int id;
    private String name;
    private Grade grade;

    public Student(int id, String name,Grade grade){
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public void setId(){
        this.id = id;
    }

    public int getId(){
        return id;
    }

    public void setName(){
        this.name = name;
    }

    public String getName(){
        return name;
    }
    public void setGrade(){
        this.grade = grade;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Student student = (Student) obj;

        return this.id == student.id;
    }


}
