
abstract class Employee {
    final String policyCode;
    int present;
    int absent;

    Employee(String code) {
        this.policyCode = code;
    }

    void recordAttendance(int p, int a) {
        present = p;
        absent = a;
    }

    abstract double deduction();

    void report() {
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Present Days: " + present);
        System.out.println("Absent Days: " + absent);
        System.out.println("Salary Deduction: " + deduction());
        System.out.println();
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(String code) {
        super(code);
    }

    @Override
    double deduction() {
        return absent * 500;
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(String code) {
        super(code);
    }

    @Override
    double deduction() {
        return absent * 300;
    }
}

public class EmployeeAttendance {

    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee("P101");
        Employee e2 = new ContractEmployee("C101");

        e1.recordAttendance(25, 5);
        e2.recordAttendance(27, 3);

        System.out.println("Permanent Employee Details");
        e1.report();

        System.out.println("Contract Employee Details");
        e2.report();
    }
}
