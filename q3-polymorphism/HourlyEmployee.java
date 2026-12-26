// Name: Asamoah Elijah Adofo
// Student ID: 22473366
// Question: 3

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0); // Call the superclass constructor with a monthly salary of 0
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hourlyRate * hoursWorked;
        } else {
            return (160 * hourlyRate) +
                ((hoursWorked - 160) * hourlyRate * 1.5);
        }
    }

    @Override
    public String getRole() {
        return "Hourly";
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    
}
