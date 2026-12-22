import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Employee[] employees = new Employee[3];

        employees[0] = new Employee();
        employees[0].setFirstName("Bagymzhan");
        employees[0].setLastName("Konus");
        employees[0].setSalary(9999999);

        employees[1] = new Employee("Yerasyl", "Konus", 100000);

        employees[2] = new Employee();
        employees[2].setFirstName("Nurly");
        employees[2].setLastName("Utepbergenova");
        employees[2].setSalary(670000);

        for (int i = 0; i < employees.length; i++) {
            System.out.println(employees[i]);
        }
    }
}