abstract class Question {
    String question;
    final int marks;

    Question(String question, int marks) {
        this.question = question;
        this.marks = marks;
    }

    abstract void evaluate();

    void display() {
        System.out.println("Question: " + question);
        System.out.println("Marks: " + marks);
    }
}

class MCQ extends Question {
    MCQ(String q, int m) {
        super(q, m);
    }

    void evaluate() {
        System.out.println("MCQ Evaluated");
    }
}

class Descriptive extends Question {
    Descriptive(String q, int m) {
        super(q, m);
    }

    void evaluate() {
        System.out.println("Descriptive Answer Evaluated");
    }
}

public class OnlineExamination {
    public static void main(String[] args) {
        Question q1 = new MCQ("What is Java?", 5);
        Question q2 = new Descriptive("Explain OOP", 10);

        q1.display();
        q1.evaluate();

        q2.display();
        q2.evaluate();
    }
}

