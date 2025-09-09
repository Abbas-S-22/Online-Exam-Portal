import java.util.*;

class Question {
    String question, optionA, optionB, optionC, optionD;
    char correctOption;

    Question(String question, String a, String b, String c, String d, char correct) {
        this.question = question;
        this.optionA = a;
        this.optionB = b;
        this.optionC = c;
        this.optionD = d;
        this.correctOption = correct;
    }

    boolean ask(Scanner sc) {
        System.out.println("\n" + question);
        System.out.println("A. " + optionA);
        System.out.println("B. " + optionB);
        System.out.println("C. " + optionC);
        System.out.println("D. " + optionD);
        System.out.print("Enter your answer (A/B/C/D): ");
        char answer = sc.next().toUpperCase().charAt(0);
        return answer == correctOption;
    }
}

class User {
    String username;
    String password;

    User(String u, String p) {
        username = u;
        password = p;
    }

    boolean login(String inputUser, String inputPass) {
        return username.equals(inputUser) && password.equals(inputPass);
    }
}

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Question> questions = new ArrayList<>();
    static User user = new User("student", "12345");  // Default user

    public static void main(String[] args) {
        initQuestions();

        System.out.println("=== Online Exam Portal ===");
        System.out.print("Enter username: ");
        String u = sc.nextLine();
        System.out.print("Enter password: ");
        String p = sc.nextLine();

        if (!user.login(u, p)) {
            System.out.println("❌ Invalid credentials. Exiting...");
            return;
        }

        System.out.println("\n✅ Login successful! Starting Exam...\n");

        int score = 0;
        for (Question q : questions) {
            if (q.ask(sc)) {
                score++;
            }
        }

        System.out.println("\n=== Exam Completed ===");
        System.out.println("Your Score: " + score + "/" + questions.size());
        if (score >= (questions.size() * 0.6)) {
            System.out.println("Result: ✅ PASS");
        } else {
            System.out.println("Result: ❌ FAIL");
        }
    }

    static void initQuestions() {
        questions.add(new Question("What is the capital of India?",
                "Mumbai", "New Delhi", "Kolkata", "Chennai", 'B'));
        questions.add(new Question("Which language is used for Android development?",
                "Python", "Java", "C", "Swift", 'B'));
        questions.add(new Question("Which one is not a Java keyword?",
                "class", "this", "then", "super", 'C'));
        questions.add(new Question("What does JVM stand for?",
                "Java Virtual Machine", "Java Verified Mode", "Just Virtual Mode", "Java View Model", 'A'));
        questions.add(new Question("Which company developed Java?",
                "Apple", "Oracle", "Google", "Sun Microsystems", 'D'));
    }
}
