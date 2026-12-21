

abstract class File {
    double size;
    static final double MAX_SIZE = 100;

    File(double size) {
        this.size = size;
    }

    void validate() {
        if (size <= MAX_SIZE) {
            System.out.println("File Valid");
        } else {
            System.out.println("File Too Large");
        }
    }

    abstract double calculateCost();
}

class ImageFile extends File {
    ImageFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size * 2;
    }
}

class VideoFile extends File {
    VideoFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size * 5;
    }
}

class DocumentFile extends File {
    DocumentFile(double size) {
        super(size);
    }

    double calculateCost() {
        return size;
    }
}

public class CloudStorage {
    public static void main(String[] args) {
        File f1 = new ImageFile(10);
        File f2 = new VideoFile(20);
        File f3 = new DocumentFile(5);

        f1.validate();
        System.out.println("Image Cost: " + f1.calculateCost());

        f2.validate();
        System.out.println("Video Cost: " + f2.calculateCost());

        f3.validate();
        System.out.println("Document Cost: " + f3.calculateCost());
    }
}
