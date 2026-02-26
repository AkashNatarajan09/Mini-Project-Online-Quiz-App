import java.util.*;

class Question {
    String question;
    String[] options;
    int correctAnswer;

    Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

public class QuizApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
                "Java loops are used for?",
                new String[]{"1. Repeating code", "2. Creating objects", "3. Memory allocation", "4. Compilation"},
                1));

        questions.add(new Question(
                "Which is a Collection class?",
                new String[]{"1. Scanner", "2. ArrayList", "3. String", "4. System"},
                2));

        questions.add(new Question(
                "Map stores?",
                new String[]{"1. Only values", "2. Only keys", "3. Key-value pairs", "4. Nothing"},
                3));

        questions.add(new Question(
                "Which loop runs at least once?",
                new String[]{"1. for", "2. while", "3. do-while", "4. foreach"},
                3));

        // Shuffle questions
        Collections.shuffle(questions);

        int score = 0;
        int qno = 1;

        for (Question q : questions) {

            System.out.println("\nQuestion " + qno++);
            System.out.println(q.question);

            for (String opt : q.options) {
                System.out.println(opt);
            }

            int answer = 0;
            long start = System.currentTimeMillis();

            while (true) {
                System.out.print("Enter answer (1-4): ");

                if (sc.hasNextInt()) {
                    answer = sc.nextInt();

                    if (answer >= 1 && answer <= 4) break;
                } else {
                    sc.next();
                }

                System.out.println("Invalid input! Enter 1-4 only.");
            }

            long end = System.currentTimeMillis();
            long seconds = (end - start) / 1000;

            if (seconds > 15) {
                System.out.println("⏰ Time exceeded! Question skipped.");
                continue;
            }

            if (answer == q.correctAnswer) {
                System.out.println("✔ Correct");
                score++;
            } else {
                System.out.println("✘ Wrong");
            }
        }

        double percent = (score * 100.0) / questions.size();

        System.out.println("\n======================");
        System.out.println("Quiz Finished");
        System.out.println("Score: " + score + "/" + questions.size());
        System.out.println("Percentage: " + percent + "%");

        if (percent >= 50) {
            System.out.println("Result: PASS 🎉");
        } else {
            System.out.println("Result: FAIL 😢");
        }
    }
}