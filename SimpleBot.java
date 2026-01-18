package bot;

import java.util.Scanner;

public class SimpleBot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hello! My name is rowan 2.0.");
        System.out.println("I was created in 2026");
        System.out.println("Please, remind me your name");

        String username = scanner.nextLine();
        System.out.printf("What a great name you have, %s", username);
        System.out.println();
        System.out.println("Let me guess your age.");
        System.out.println("Enter remainders of dividing your age by 3, 5 and 7.");

        int remainderBy3 = scanner.nextInt();
        int remainderBy5 = scanner.nextInt();
        int remainderBy7 = scanner.nextInt();
        int ageGuess = (remainderBy3 * 70 + remainderBy5 * 21 + remainderBy7 * 15) % 105;
        System.out.printf("Your age is %d; that's a good time to start programming!", ageGuess);
        System.out.println();

        System.out.println("Now I will prove to you that i can count to any number you want.");
        int numberToCountTo = scanner.nextInt();
        for (int i = 0; i <= numberToCountTo; i++) {
            System.out.println(i +"!");
        }
        System.out.println("Completed, have a nice day!");

        System.out.println("Lets test your programing knowledge.");
        System.out.println("What does this symbol mean && ?");
        System.out.println("1. OR");
        System.out.println("2. AND");
        System.out.println("3. EQUALS TO");
        System.out.println("4. NOT EQUALS TO");

        boolean hasAnsweredCorrectly = false;
        while (!hasAnsweredCorrectly) {
            int answer = scanner.nextInt();
            if (answer == 1) {
                System.out.println("Please, try again.");
                continue;
            }else if (answer == 2) {
                System.out.println("Congratulations, have a nice day!");
                hasAnsweredCorrectly = true;
                break;
            }else if (answer == 3) {
                System.out.println("Please, try again.");
                continue;
            }else if(answer == 4) {
                System.out.println("Please, try again.");
                continue;
            }
        }
    }
}
