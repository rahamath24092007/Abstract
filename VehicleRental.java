
abstract class Vehicle {
    final String regNo;
    double rate;

    Vehicle(String no, double rate) {
        regNo = no;
        this.rate = rate;
    }

    abstract double calculateRent();

    void display() {
        System.out.println("Registration: " + regNo);
        System.out.println("Rent: " + calculateRent());
    }
}

class Car extends Vehicle {
    Car(String no, double rate) {
        super(no, rate);
    }

    double calculateRent() {
        return rate * 4;
    }
}

class Bike extends Vehicle {
    Bike(String no, double rate) {
        super(no, rate);
    }

    double calculateRent() {
        return rate * 2;
    }
}

public class VehicleRental {
    public static void main(String[] args) {
        Vehicle v1 = new Car("TN38AB1234", 1000);
        Vehicle v2 = new Bike("TN38CD5678", 500);

        v1.display();
        v2.display();
    }
}
