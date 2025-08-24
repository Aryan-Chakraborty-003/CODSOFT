import java.util.*;

public class NumberGame {
    public static Scanner sc = new Scanner(System.in);
    public static int points = 0;

    public static void playGame() {
        int guess = 5;
        int num = (int) (Math.random() * 100) + 1;
        boolean flag = false;
        while (guess > 0) {
            System.out.println("You have " + guess + " guesses left");
            System.out.print("Enter the number you have guessed : ");
            int input = sc.nextInt();
            if (input == num) {
                System.out.println("Congratulations!!! Your guess is absolutely correct");
                flag = true;
                if(guess==5) {
                    points += 10;
                }
                else if(guess==4) {
                    points += 7;
                }
                else if(guess==3) {
                    points += 5;
                }
                else if(guess==2) {
                    points += 2;
                }
                else {
                    points += 1;
                }
                break;
            } 
            else {
                System.out.println("Wrong guess");
                int diff = Math.abs(num - input);
                if (input < num) {
                    if (diff > 50) {
                        System.out.println("You guessed way too low!");
                    } 
                    else if (diff > 20) {
                        System.out.println("You guessed too low!");
                    } 
                    else {
                        System.out.println("You guessed a bit lower than the actual number!");
                    }
                } 
                else {
                    if (diff > 50) {
                        System.out.println("You guessed way too high!");
                    } 
                    else if (diff > 20) {
                        System.out.println("You guessed too high!");
                    } 
                    else {
                        System.out.println("You guessed a bit higher than the actual number!");
                    }
                }
                System.out.println("Try again!");
                System.out.println();
            }
            guess--;
        }
        if (!flag) {
            System.out.println("The number was " + num);
            System.out.println("Better luck next time!");
        }
        System.out.println("Points : "+points);
        System.out.println("--------------------------------------------------------------");
    }

    public static void main(String[] args) {
        System.out.println("Welcome to Number Guessing Game!");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Guess a number between 1 and 100.");
        char choice = 'Y';
        while (Character.toUpperCase(choice)!='X') {
            playGame();
            System.out.println();
            System.out.println("Play another round?");
            System.out.println("Enter [X] to Quit... or anything else to continue the game");
            choice = sc.next().charAt(0);
        }
        System.out.println("Thank you for playing!");
        System.out.println("Your final score: " + points);
    }
}
