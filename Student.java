public class Student extends Person {

    String department;
    double gpa;

    public Student(int id, String name, String department, double gpa) {
        super(id, name);
        this.department = department;
        this.gpa = gpa;
    }


    @Override
    public void show() {
        System.out.println(id + " " + name + " " + department + " " + gpa);
    }
}