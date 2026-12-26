// Name: Asamoah Elijah Adofo
// Student ID: 22473366
// Question: 2
public class Taxi extends Vehicle{
    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg,4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = baseFare + (1.50 * km);

        if (airConditioned) {
            fare *= 1.20;
        }

        return fare;
    }
    @Override
    public String getDetails() {
        return super.getDetails() + " | Air Conditioned: " + (airConditioned ? "Yes" : "No");
    }

}
