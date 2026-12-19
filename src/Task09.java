import java.util.Scanner;

class Employee {
    String name;
    double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class Task09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Employee[] employees = new Employee[n];
        double total = 0;

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            double salary = sc.nextDouble();
            employees[i] = new Employee(name, salary);
            total += salary;
        }

        double average = total / n;
        for (Employee e : employees) {
            if (e.salary > average) {
                System.out.println(e.name);
            }
        }
        sc.close();
    }
}