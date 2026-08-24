public class Student extends Person {

    public Student(String name) {

        super(name);
    }

    @Override
    public double getDiscount() {

        return 0.20;
    }

    @Override
    public String getType() {

        return "Student";
    }
}