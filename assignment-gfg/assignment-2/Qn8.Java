import java.util.*;

class Employee {
    int id;
    String name;
    double basic;
    Employee(int id, String name, double basic) {
        this.id = id;
        this.name = name;
        this.basic = basic;
    }
    double calculateSalary() { return basic; }
}

class Developer extends Employee {
    Developer(int id, String name, double basic) { super(id, name, basic); }
    double calculateSalary() { return basic + 10000; }
}

class Manager extends Employee {
    Manager(int id, String name, double basic) { super(id, name, basic); }
    double calculateSalary() { return basic + 10000 + 5000; }
}

class Intern extends Employee {
    Intern(int id, String name, double basic) { super(id, name, basic); }
    double calculateSalary() { return basic; }
}

public class Payroll {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Employee[] e = new Employee[n];
        for (int i = 0; i < n; i++) {
            String type = sc.next();
            int id = sc.nextInt();
            String name = sc.next();
            double basic = sc.nextDouble();
            if (type.equals("Developer")) e[i] = new Developer(id, name, basic);
            else if (type.equals("Manager")) e[i] = new Manager(id, name, basic);
            else e[i] = new Intern(id, name, basic);
        }
        System.out.println("Employee Payroll");
        for (Employee emp : e) {
            System.out.println("ID: " + emp.id);
            System.out.println("Name: " + emp.name);
            System.out.println("Type: " + emp.getClass().getSimpleName());
            System.out.printf("Salary: ₹%.2f\n\n", emp.calculateSalary());
        }
    }
}
