public class Main {

    public static void main(String[] args) {

        Employee emp1 = new Employee(101, "Siva", "IT", 45000);

        Employee emp2 = new Employee(102, "Kesava", "HR", 35000);

        Employee emp3 = new Employee(103, "Naidu", "Finance", 28000);

        System.out.println("Employee Management System");

        emp1.displayEmployeeDetails();
        emp2.displayEmployeeDetails();
        emp3.displayEmployeeDetails();
    }
}
