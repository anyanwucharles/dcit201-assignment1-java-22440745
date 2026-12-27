public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "EMP-001", 4500.0),
            new HourlyEmployee("Kwame Boateng", "EMP-002", 35.0, 175.0),
            new CommissionEmployee("Efua Owusu", "EMP-003", 2000.0, 15000.0, 0.08),
            new Intern("Kojo Appiah", "EMP-004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[0];
        System.out.printf("Bonus (default 10%%) for %s: GHS %.2f%n",
            sample.getName(),
            Payroll.calculateBonus(sample)
        );
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n",
            sample.getName(),
            Payroll.calculateBonus(sample, 15.0)
        );

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}