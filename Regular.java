public class Regular extends Person {

    public Regular(String name) {

        super(name);
    }

    @Override
    public double getDiscount() {

        return 0;
    }

    @Override
    public String getType() {

        return "Regular";
    }
}