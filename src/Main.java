import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random rand = new Random();

        int die1 = rand.nextInt(6) + 1;
        int die2 = rand.nextInt(6) + 1;
        int sum = die1 + die2;
        int point = 0;
        String response = "";
        boolean playAgain = true;
        boolean roundOver = false;

        while (playAgain)
        {
            System.out.println("- New Game -");


            System.out.println("You rolled: " + die1 + " + " + die2 + " = " + sum);

            if (sum == 2 || sum == 3 || sum == 12)
            {
                System.out.println("Craps! You lose.");
            }
            else if (sum == 7 || sum == 11)
            {
                System.out.println("Natural! You win!");
            }
            else
            {
                point = sum;
                System.out.println("The point = " + point);
                roundOver = false;

                while (!roundOver)
                {
                    System.out.println("New roll");
                    die1 = rand.nextInt(6) + 1;
                    die2 = rand.nextInt(6) + 1;
                    sum = die1 + die2;

                    System.out.println("You rolled: " + die1 + " + " + die2 + " = " + sum);

                    if (sum == point)
                    {
                        System.out.println("Made the point! You win!");
                        roundOver = true;
                    }
                    else if (sum == 7)
                    {
                        System.out.println("Got a 7! You lose!");
                        roundOver = true;
                    }
                    else
                    {
                        System.out.println("Trying for point...");
                    }
                }
            }

            System.out.print("Would you like to play again? (y/n): ");
            response = in.next();
            if (!response.equalsIgnoreCase("y")) {
                playAgain = false;
            }
        }

        System.out.println("Thanks for playing!");
        System.exit(0);
    }
}
