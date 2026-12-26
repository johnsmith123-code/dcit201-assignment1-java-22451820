// Name: Theophilus Yalley
// Student ID: 22451820
// Question 3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        // Create one employee of each type
        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 3000),
            new HourlyEmployee("Kojo Asare", "ST002", 20, 180),
            new CommissionEmployee("Akosua Boateng", "ST003", 2000, 10000, 0.05),
            new Intern("Yaw Owusu", "ST004")
        };

        // Print employee details and pay
        for (Employee employee : staff) {
            System.out.println(employee);
        }

        // Print total payroll
        System.out.printf("Total payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        // Test both bonus methods
        System.out.printf("Ama 10%% bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("Ama 15%% bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        // Describe every employee
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}