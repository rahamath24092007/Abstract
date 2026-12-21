
abstract class RobotModule {
    final int moduleId;

    RobotModule(int id) {
        moduleId = id;
    }

    void initialize() {
        System.out.println("Module " + moduleId + " Initialized");
    }

    abstract void operate();
}

class Navigation extends RobotModule {
    Navigation(int id) {
        super(id);
    }

    void operate() {
        System.out.println("Navigation Started");
    }
}

class ObjectDetection extends RobotModule {
    ObjectDetection(int id) {
        super(id);
    }

    void operate() {
        System.out.println("Object Detection Started");
    }
}

class ObstacleAvoidance extends RobotModule {
    ObstacleAvoidance(int id) {
        super(id);
    }

    void operate() {
        System.out.println("Obstacle Avoidance Started");
    }
}

public class RobotControl {
    public static void main(String[] args) {
        RobotModule r1 = new Navigation(1);
        RobotModule r2 = new ObjectDetection(2);
        RobotModule r3 = new ObstacleAvoidance(3);

        r1.initialize();
        r1.operate();

        r2.initialize();
        r2.operate();

        r3.initialize();
        r3.operate();
    }
}
