/**
 * Question - one question of an exam.
 * It stores the question text, the correct answer and how many points it is worth.
 */
public class Question {

    // ===== Attributes (fields) =====
    // Fields are private, so they can be changed only through setters (encapsulation).
    // Default values are used if a setter rejects a wrong value.
    private String text = "No text";
    private String correctAnswer = "";
    private int points = 1;

    // ===== Constructors =====

    // Full constructor: all values are given
    public Question(String text, String correctAnswer, int points) {
        setText(text);
        setCorrectAnswer(correctAnswer);
        setPoints(points);
    }

    // Short constructor: points are not given, so the question is worth 1 point
    public Question(String text, String correctAnswer) {
        this(text, correctAnswer, 1); // calls the full constructor above
    }

    // ===== Getters =====

    public String getText() {
        return text;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public int getPoints() {
        return points;
    }

    // ===== Setters (with simple validation) =====

    public void setText(String text) {
        if (text == null || text.isEmpty()) {
            System.out.println("Error: question text cannot be empty.");
            return;
        }
        this.text = text;
    }

    public void setCorrectAnswer(String correctAnswer) {
        if (correctAnswer == null || correctAnswer.isEmpty()) {
            System.out.println("Error: correct answer cannot be empty.");
            return;
        }
        this.correctAnswer = correctAnswer;
    }

    public void setPoints(int points) {
        if (points <= 0) {
            System.out.println("Error: points must be greater than 0. Value " + points + " was rejected.");
            return;
        }
        this.points = points;
    }

    // ===== Methods =====

    // Checks the candidate's answer. Upper/lower case and extra spaces do not matter.
    public boolean isCorrect(String answer) {
        if (answer == null) {
            return false;
        }
        return correctAnswer.equalsIgnoreCase(answer.trim());
    }

    // Returns true if this question is worth more points than the other one
    public boolean isWorthMoreThan(Question other) {
        return this.points > other.points;
    }

    @Override
    public String toString() {
        return "Question{text='" + text + "', points=" + points + "}";
    }
}
