public class Employee extends Person {

    public Employee(String name) {

        super(name);
    }

    @Override
    public double getDiscount() {

        return 0.10;
    }

    @Override
    public String getType() {

        return "Employee";
    }
}