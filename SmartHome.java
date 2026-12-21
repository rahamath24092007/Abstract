
abstract class Device {
    final int deviceId;

    Device(int id) {
        deviceId = id;
    }

    void off() {
        System.out.println("Device OFF");
    }

    abstract void on();
}

class Light extends Device {
    Light(int id) {
        super(id);
    }

    void on() {
        System.out.println("Light ON");
    }
}

class Fan extends Device {
    Fan(int id) {
        super(id);
    }

    void on() {
        System.out.println("Fan ON");
    }
}

class AC extends Device {
    AC(int id) {
        super(id);
    }

    void on() {
        System.out.println("AC ON");
    }
}

public class SmartHome {
    public static void main(String[] args) {
        Device d1 = new Light(1);
        Device d2 = new Fan(2);
        Device d3 = new AC(3);

        d1.on();
        d1.off();

        d2.on();
        d2.off();

        d3.on();
        d3.off();
    }
}

