// Name: Ebenezer Baidoo | Student ID: 22479891 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Esi Owusu", "ST001", 5000),
            new HourlyEmployee("Yaw Boateng", "ST002", 25, 170),
            new CommissionEmployee("Akua Mensah", "ST003", 2000, 10000, 0.05),
            new Intern("Kofi Addo", "ST004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
