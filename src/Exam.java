/**
 * Exam - a test that consists of several questions.
 * It knows its title, duration, passing percent and keeps its questions in an array.
 */
public class Exam {

    // ===== Attributes (fields) =====
    private String title = "Untitled exam";
    private int durationMinutes = 60;
    private int passingPercent = 50;     // minimum % of points needed to pass
    private Question[] questions;        // array of questions
    private int questionCount = 0;       // how many questions are really added

    // ===== Constructors =====

    // Full constructor
    public Exam(String title, int durationMinutes, int passingPercent, int maxQuestions) {
        setTitle(title);
        setDurationMinutes(durationMinutes);
        setPassingPercent(passingPercent);
        if (maxQuestions <= 0) {
            maxQuestions = 10; // safe default size
        }
        questions = new Question[maxQuestions];
    }

    // Short constructor: default duration (60 min) and passing percent (50%)
    public Exam(String title, int maxQuestions) {
        this(title, 60, 50, maxQuestions);
    }

    // ===== Getters =====

    public String getTitle() {
        return title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getPassingPercent() {
        return passingPercent;
    }

    public int getQuestionCount() {
        return questionCount;
    }

    // Returns one question by its index (or null if the index is wrong)
    public Question getQuestion(int index) {
        if (index < 0 || index >= questionCount) {
            return null;
        }
        return questions[index];
    }

    // ===== Setters (with simple validation) =====

    public void setTitle(String title) {
        if (title == null || title.isEmpty()) {
            System.out.println("Error: exam title cannot be empty.");
            return;
        }
        this.title = title;
    }

    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) {
            System.out.println("Error: duration must be greater than 0. Value " + durationMinutes + " was rejected.");
            return;
        }
        this.durationMinutes = durationMinutes;
    }

    public void setPassingPercent(int passingPercent) {
        if (passingPercent < 0 || passingPercent > 100) {
            System.out.println("Error: passing percent must be from 0 to 100. Value " + passingPercent + " was rejected.");
            return;
        }
        this.passingPercent = passingPercent;
    }

    // ===== Methods =====

    // Adds a question to the exam if there is free space in the array
    public void addQuestion(Question question) {
        if (questionCount >= questions.length) {
            System.out.println("Error: cannot add more questions, the exam is full.");
            return;
        }
        questions[questionCount] = question;
        questionCount++;
    }

    // Sum of points of all questions
    public int getMaxScore() {
        int sum = 0;
        for (int i = 0; i < questionCount; i++) {
            sum = sum + questions[i].getPoints();
        }
        return sum;
    }

    // Checks the candidate's answers and gives points for every correct one.
    // answers[0] is the answer to question 0, answers[1] to question 1, and so on.
    public void checkAnswers(Candidate candidate, String[] answers) {
        candidate.resetScore();
        for (int i = 0; i < questionCount; i++) {
            if (i < answers.length && questions[i].isCorrect(answers[i])) {
                candidate.addPoints(questions[i].getPoints());
            }
        }
    }

    // Candidate's result in percent
    public double getPercent(Candidate candidate) {
        int maxScore = getMaxScore();
        if (maxScore == 0) {
            return 0;
        }
        return candidate.getScore() * 100.0 / maxScore;
    }

    // true if the candidate got enough percent to pass
    public boolean isPassed(Candidate candidate) {
        return getPercent(candidate) >= passingPercent;
    }

    // Prints all questions of the exam
    public void printQuestions() {
        System.out.println("Questions of '" + title + "':");
        for (int i = 0; i < questionCount; i++) {
            System.out.println("  " + (i + 1) + ". " + questions[i].getText()
                    + " (" + questions[i].getPoints() + " pts)");
        }
    }

    @Override
    public String toString() {
        return "Exam{title='" + title + "', duration=" + durationMinutes + " min"
                + ", passing=" + passingPercent + "%"
                + ", questions=" + questionCount
                + ", maxScore=" + getMaxScore() + "}";
    }
}
