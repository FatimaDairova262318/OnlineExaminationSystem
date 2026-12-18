/**
 * Assignment 1 - Online Examination System (subject area #21).
 * Classes: Question, Candidate, Exam.
 * Here we create objects, print them and compare them.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("========== 1. CREATING QUESTIONS ==========");
        Question q1 = new Question("Which keyword creates a new object?", "new", 2);
        Question q2 = new Question("What is the default value of an int field?", "0"); // 1 point (short constructor)
        Question q3 = new Question("Which method is the entry point of a Java program?", "main", 2);
        Question q4 = new Question("Which access modifier makes a field visible only inside its class?", "private", 3);
        Question q5 = new Question("What does JVM stand for?", "Java Virtual Machine", 2);

        System.out.println(q1);
        System.out.println(q2);
        System.out.println(q3);
        System.out.println(q4);
        System.out.println(q5);

        System.out.println();
        System.out.println("========== 2. CREATING EXAMS ==========");
        Exam javaExam = new Exam("Java Basics Exam", 90, 60, 5);
        javaExam.addQuestion(q1);
        javaExam.addQuestion(q2);
        javaExam.addQuestion(q3);
        javaExam.addQuestion(q4);
        javaExam.addQuestion(q5);

        Exam miniTest = new Exam("OOP Mini Test", 2); // short constructor: 60 min, 50%
        miniTest.addQuestion(q1);
        miniTest.addQuestion(q4);
        System.out.println("Trying to add a 3rd question to the mini test (it has only 2 places):");
        miniTest.addQuestion(q3); // the array is full -> error message

        System.out.println(javaExam);
        System.out.println(miniTest);
        javaExam.printQuestions();

        System.out.println();
        System.out.println("========== 3. CREATING CANDIDATES ==========");
        Candidate c1 = new Candidate("Aigerim Sadykova", "aigerim@astanait.edu.kz");
        Candidate c2 = new Candidate("Timur Bekov", "timur@astanait.edu.kz");
        Candidate c3 = new Candidate("Dana Nurlanova", "dana@astanait.edu.kz");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);

        System.out.println();
        System.out.println("========== 4. TAKING THE EXAM ==========");
        String[] answers1 = {"new", "0", "main", "private", "java virtual machine"};
        String[] answers2 = {"new", "null", "main", "public", "Java Virtual Machine"};
        String[] answers3 = {"class", "0", "start", "private", "JVM"};

        javaExam.checkAnswers(c1, answers1);
        javaExam.checkAnswers(c2, answers2);
        javaExam.checkAnswers(c3, answers3);

        Candidate[] candidates = {c1, c2, c3};
        for (int i = 0; i < candidates.length; i++) {
            Candidate c = candidates[i];
            String result;
            if (javaExam.isPassed(c)) {
                result = "PASSED";
            } else {
                result = "FAILED";
            }
            System.out.println(c.getFullName() + ": " + c.getScore() + "/" + javaExam.getMaxScore()
                    + " points (" + javaExam.getPercent(c) + "%) -> " + result);
        }

        System.out.println();
        System.out.println("========== 5. COMPARING CANDIDATES ==========");
        if (c1.hasHigherScoreThan(c2)) {
            System.out.println(c1.getFullName() + " has a higher score than " + c2.getFullName());
        } else if (c2.hasHigherScoreThan(c1)) {
            System.out.println(c2.getFullName() + " has a higher score than " + c1.getFullName());
        } else {
            System.out.println(c1.getFullName() + " and " + c2.getFullName() + " have the same score");
        }

        // Find the best candidate among all of them
        Candidate best = candidates[0];
        for (int i = 1; i < candidates.length; i++) {
            if (candidates[i].hasHigherScoreThan(best)) {
                best = candidates[i];
            }
        }
        System.out.println("Best candidate: " + best.getFullName() + " with " + best.getScore() + " points");

        // Count how many candidates passed
        int passedCount = 0;
        for (int i = 0; i < candidates.length; i++) {
            if (javaExam.isPassed(candidates[i])) {
                passedCount++;
            }
        }
        System.out.println("Passed: " + passedCount + " of " + candidates.length + " candidates");

        System.out.println();
        System.out.println("========== 6. COMPARING QUESTIONS ==========");
        if (q4.isWorthMoreThan(q1)) {
            System.out.println("Question 4 (" + q4.getPoints() + " pts) is worth more than question 1 ("
                    + q1.getPoints() + " pts)");
        }

        // Find the most valuable question in the exam
        Question hardest = javaExam.getQuestion(0);
        for (int i = 1; i < javaExam.getQuestionCount(); i++) {
            if (javaExam.getQuestion(i).isWorthMoreThan(hardest)) {
                hardest = javaExam.getQuestion(i);
            }
        }
        System.out.println("The most valuable question: " + hardest);

        System.out.println();
        System.out.println("========== 7. COMPARING EXAMS ==========");
        if (javaExam.getDurationMinutes() > miniTest.getDurationMinutes()) {
            System.out.println(javaExam.getTitle() + " is longer than " + miniTest.getTitle());
        } else if (javaExam.getDurationMinutes() < miniTest.getDurationMinutes()) {
            System.out.println(miniTest.getTitle() + " is longer than " + javaExam.getTitle());
        } else {
            System.out.println("Both exams have the same duration");
        }
        System.out.println(javaExam.getTitle() + " max score: " + javaExam.getMaxScore()
                + ", " + miniTest.getTitle() + " max score: " + miniTest.getMaxScore());

        System.out.println();
        System.out.println("========== 8. USING SETTERS ==========");
        javaExam.setDurationMinutes(100);      // correct value -> changed
        javaExam.setDurationMinutes(-10);     // wrong value -> rejected
        q2.setPoints(0);                      // wrong value -> rejected
        c3.setEmail("dana.gmail.com");        // wrong value -> rejected
        c3.setEmail("dana.n@gmail.com");      // correct value -> changed
        System.out.println(javaExam);
        System.out.println(q2);
        System.out.println(c3);

        System.out.println();
        System.out.println("========== 9. COMPARING REFERENCES (==) ==========");
        Candidate sameAsC1 = c1;
        Candidate copyOfC1 = new Candidate("Aigerim Sadykova", "aigerim@astanait.edu.kz", 10);
        System.out.println("c1 == sameAsC1: " + (c1 == sameAsC1) + "  (same object in memory)");
        System.out.println("c1 == copyOfC1: " + (c1 == copyOfC1) + " (different objects, even with the same data)");
        System.out.println("Same name? " + c1.getFullName().equals(copyOfC1.getFullName()));
    }
}
