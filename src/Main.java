
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score = 0;

        System.out.println("==========================");
        System.out.println("       QUIZMASTER");
        System.out.println("==========================");
        System.out.println("Welcome to the Java Quiz!");
        
        // Question 1
        System.out.println("\nQ1. Who developed Java?");
        System.out.println("1. Microsoft");
        System.out.println("2. Sun Microsystems");
        System.out.println("3. Google");
        System.out.println("4. Apple");
        System.out.print("Your answer: ");

        int ans1 = sc.nextInt();

        if (ans1 == 2) {
            System.out.println("Correct!");
            score++;
        } else {
            System.out.println("Wrong! Correct answer is 2.");
        }

        // Question 2
        System.out.println("\nQ2. Which keyword creates an object?");
        System.out.println("1. class");
        System.out.println("2. static");
        System.out.println("3. new");
        System.out.println("4. void");
        System.out.print("Your answer: ");

        int ans2 = sc.nextInt();

        if (ans2 == 3) {
            System.out.println("Correct!");
            score++;
        } else {
            System.out.println("Wrong! Correct answer is 3.");
        }

        // Question 3
        System.out.println("\nQ3. Which method starts Java execution?");
        System.out.println("1. start()");
        System.out.println("2. main()");
        System.out.println("3. run()");
        System.out.println("4. execute()");
        System.out.print("Your answer: ");

        int ans3 = sc.nextInt();

        if (ans3 == 2) {
            System.out.println("Correct!");
            score++;
        } else {
            System.out.println("Wrong! Correct answer is 2.");
        }

        // Question 4
        System.out.println("\nQ4. Which data type stores true or false?");
        System.out.println("1. int");
        System.out.println("2. String");
        System.out.println("3. double");
        System.out.println("4. boolean");
        System.out.print("Your answer: ");

        int ans4 = sc.nextInt();

        if (ans4 == 4) {
            System.out.println("Correct!");
            score++;
        } else {
            System.out.println("Wrong! Correct answer is 4.");
        }

        // Question 5
        System.out.println("\nQ5. Which symbol ends a Java statement?");
        System.out.println("1. .");
        System.out.println("2. ,");
        System.out.println("3. ;");
        System.out.println("4. :");
        System.out.print("Your answer: ");

        int ans5 = sc.nextInt();

        if (ans5 == 3) {
            System.out.println("Correct!");
            score++;
        } else {
            System.out.println("Wrong! Correct answer is 3.");
        }

        // Final result
        System.out.println("\n==========================");
        System.out.println("       QUIZ RESULTS");
        System.out.println("==========================");

        System.out.println("Total Questions: 5");
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " + (5 - score));

        double percentage = (score / 5.0) * 100;

        System.out.println("Percentage: " + percentage + "%");

        sc.close();
    }
}
 