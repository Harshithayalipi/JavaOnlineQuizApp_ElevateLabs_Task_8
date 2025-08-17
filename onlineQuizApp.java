import java.util.*;

class OnlineQuizApp {
    String question;
    String[] options;
    int correctAnswer;

    OnlineQuizApp(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int option = 0;
        while (true) {
            System.out.println("         *******            ");
            System.out.println("   Welcome to Online Quiz App   ");
            System.out.println("         *******");
            System.out.println("1. Start Test");
            System.out.println("2. Exit");
            System.out.print("Choose an option (1 or 2): ");
            option = sc.nextInt();

            if (option == 1 || option == 2) {
                break; // valid choice
            } else {
                System.out.println("Invalid choice! Please select 1 or 2.\n");
            }
        }

        if (option == 2) {
            System.out.println("Exiting... Thank you, Have a Good Day!");
            sc.close();
            return;
        }

        // Questions
        List<OnlineQuizApp> questions = new ArrayList<>();
        questions.add(new OnlineQuizApp("1. Who is the father of Java programming?",
                new String[]{"1. James Gosling", "2. Dennis Ritchie", "3. Bjarne Stroustrup", "4. Guido van Rossum"}, 1));
        questions.add(new OnlineQuizApp("2. Which keyword is used to inherit a class in Java?",
                new String[]{"1. this", "2. super", "3. extends", "4. implements"}, 3));
        questions.add(new OnlineQuizApp("3. Which SQL command is used to remove a table?",
                new String[]{"1. DELETE", "2. REMOVE", "3. DROP", "4. TRUNCATE"}, 3));
        questions.add(new OnlineQuizApp("4. What is the default value of int in Java?",
                new String[]{"1. 0", "2. null", "3. garbage value", "4. not defined"}, 1));
        questions.add(new OnlineQuizApp("5. Which SQL clause is used to filter records?",
                new String[]{"1. ORDER BY", "2. WHERE", "3. GROUP BY", "4. HAVING"}, 2));
        questions.add(new OnlineQuizApp("6. Which concept in Java is achieved by method overloading?",
                new String[]{"1. Inheritance", "2. Polymorphism", "3. Encapsulation", "4. Abstraction"}, 2));
        questions.add(new OnlineQuizApp("7. Which SQL function is used to count records?",
                new String[]{"1. SUM()", "2. COUNT()", "3. TOTAL()", "4. NUMBER()"}, 2));
        questions.add(new OnlineQuizApp("8. Which collection class allows duplicates in Java?",
                new String[]{"1. HashSet", "2. TreeSet", "3. ArrayList", "4. HashMap"}, 3));
        questions.add(new OnlineQuizApp("9. Which SQL keyword is used to sort results?",
                new String[]{"1. SORT", "2. ORDER BY", "3. GROUP BY", "4. ARRANGE"}, 2));
        questions.add(new OnlineQuizApp("10. Which method is the entry point of a Java program?",
                new String[]{"1. start()", "2. init()", "3. run()", "4. main()"}, 4));

        int score = 0;

        for (OnlineQuizApp q : questions) {
            System.out.println();
            System.out.println(q.question);
            for (String optionText : q.options) {
                System.out.println(optionText);
            }

            System.out.print("Your answer (1-4): ");
            int userAnswer = sc.nextInt();

            if (userAnswer == q.correctAnswer) {
                System.out.println("Correct.");
                score++;
            } else {
                System.out.println("Incorrect.");
            }
        }

        System.out.println("\n You Have Completed The Quiz.");
        System.out.println("Your Score: " + score + "/" + questions.size());

        System.out.print("\nDo you want to see all correct answers? (yes/no): ");
        String choice = sc.next();

        if (choice.equalsIgnoreCase("yes")) {
            System.out.println("\nCorrect Answers:");
            for (OnlineQuizApp q : questions) {
                System.out.println(q.question);
                System.out.println("Correct Answer: " + q.options[q.correctAnswer - 1]);
                System.out.println();
            }
        }

        System.out.println("Thank you for playing the Quiz!");
        sc.close();
    }
}
