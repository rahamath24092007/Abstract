

abstract class Patient {
    final int id;
    String name;

    Patient(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract double treatmentCharge();

    void display() {
        System.out.println("Patient ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Charge: " + treatmentCharge());
    }
}

class Inpatient extends Patient {
    Inpatient(int id, String name) {
        super(id, name);
    }

    double treatmentCharge() {
        return 5000;
    }
}

class Outpatient extends Patient {
    Outpatient(int id, String name) {
        super(id, name);
    }

    double treatmentCharge() {
        return 1000;
    }
}

public class HospitalManagement {
    public static void main(String[] args) {
        Patient p1 = new Inpatient(1, "Arun");
        Patient p2 = new Outpatient(2, "Kumar");

        p1.display();
        p2.display();
    }
}
