// Name: Asamoah Elijah Adofo
// Student ID: 22473366
// Question: 2

public class VipBus extends IntercityBus {
    private final boolean hasWifi;

    public VipBus(String reg, int capacity, double baseFare,String company, boolean hasWifi) {
        super(reg, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    public boolean hasWifi() {
        return hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | WiFi: " + (hasWifi ? "Yes" : "No");
    }
}
