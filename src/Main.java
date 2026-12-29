
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score = 0;

        System.out.println("===== QUIZMASTER =====");
        System.out.println("Welcome Avi!");
        
        System.out.println("\nQ1. Which language are we using?");
        System.out.println("1. Python");
        System.out.println("2. Java");
        System.out.println("3. C++");
        System.out.println("4. HTML");

        System.out.print("Enter your answer: ");
        int answer = sc.nextInt();

        if (answer == 2) {
            System.out.println("Correct Answer!");
            score++;
        } else {
            System.out.println("Wrong Answer!");
        }

        System.out.println("\nYour Score: " + score);

        sc.close();
    }
}
