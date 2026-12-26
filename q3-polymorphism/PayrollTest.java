// Name: Asamoah Elijah Adofo
// Student ID: 22473366
// Question: 3

public class PayrollTest {
    public static void main(String[] args) {

    Employee employee1 = new Employee("Ama", "EMP001", 3000);
    HourlyEmployee employee2 = new HourlyEmployee("Kofi", "EMP002", 20, 180);
    CommissionEmployee employee3 = new CommissionEmployee("Yaw", "EMP003", 2500, 10000, 0.05);
    Intern employee4 = new Intern("Akosua", "EMP004");

    Employee[] staff = {
    employee1,
    employee2,
    employee3,
    employee4};

    for (Employee employee : staff) {
    System.out.println(employee);
    }
    System.out.println("Total Payroll: GHS " + Payroll.totalPayroll(staff));

    System.out.println("10% Bonus: GHS " + Payroll.calculateBonus(employee1));
    System.out.println("15% Bonus: GHS " + Payroll.calculateBonus(employee1, 15));

    for (Employee employee : staff) {
    Payroll.describe(employee);
    }
        
}}
