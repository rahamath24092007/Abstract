abstract class Employee {
    final int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract double calculateSalary();

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class TeachingStaff extends Employee {
    TeachingStaff(int id, String name) {
        super(id, name);
    }

    double calculateSalary() {
        return 30000;
    }
}

class AdministrativeStaff extends Employee {
    AdministrativeStaff(int id, String name) {
        super(id, name);
    }

    double calculateSalary() {
        return 25000;
    }
}

public class UniversityManagement {
    public static void main(String[] args) {
        Employee e1 = new TeachingStaff(101, "Ravi");
        Employee e2 = new AdministrativeStaff(102, "Priya");

        e1.display();
        e2.display();
    }
}
