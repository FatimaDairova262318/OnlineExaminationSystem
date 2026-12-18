/**
 * Candidate - a person who takes an exam.
 * It stores the candidate's name, e-mail and the score he/she got.
 */
public class Candidate {

    // ===== Attributes (fields) =====
    private String fullName = "Unknown";
    private String email = "no-email";
    private int score = 0;

    // ===== Constructors =====

    // Constructor for a new candidate: the score starts from 0
    public Candidate(String fullName, String email) {
        setFullName(fullName);
        setEmail(email);
    }

    // Constructor with a score (for example, if the result is already known)
    public Candidate(String fullName, String email, int score) {
        this(fullName, email); // calls the constructor above
        setScore(score);
    }

    // ===== Getters =====

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public int getScore() {
        return score;
    }

    // ===== Setters (with simple validation) =====

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isEmpty()) {
            System.out.println("Error: name cannot be empty.");
            return;
        }
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            System.out.println("Error: e-mail '" + email + "' is not valid (it must contain @).");
            return;
        }
        this.email = email;
    }

    public void setScore(int score) {
        if (score < 0) {
            System.out.println("Error: score cannot be negative.");
            return;
        }
        this.score = score;
    }

    // ===== Methods =====

    // Adds points for a correct answer
    public void addPoints(int points) {
        if (points > 0) {
            score = score + points;
        }
    }

    // Sets the score back to 0 (before taking an exam)
    public void resetScore() {
        score = 0;
    }

    // Compares two candidates: true if this candidate has more points
    public boolean hasHigherScoreThan(Candidate other) {
        return this.score > other.score;
    }

    @Override
    public String toString() {
        return "Candidate{name='" + fullName + "', email='" + email + "', score=" + score + "}";
    }
}
