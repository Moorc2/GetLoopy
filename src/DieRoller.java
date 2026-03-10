import java.util.Scanner;
import java.util.Random;

public class DieRoller // Assuming this was spelled incorrectly in the Lab document ("DieRollar")
{
    public static void main(String[] args)
    {
        Random rnd = new Random();
        Scanner in = new Scanner(System.in);

        String again = "Y";
        boolean validInput;

        while(again.equalsIgnoreCase("Y"))
        {
            int rollCount = 1;
            boolean triples = false;

            System.out.printf("\n%-6s %6s %6s %6s %6s\n", "Roll", "Die1", "Die2", "Die3", "Sum");
            System.out.println("------------------------------------------------");

            while(!triples)
            {
                int die1 = rnd.nextInt(6) + 1;
                int die2 = rnd.nextInt(6) + 1;
                int die3 = rnd.nextInt(6) + 1;

                int sum = die1 + die2 + die3;

                System.out.printf("%-6d %6d %6d %6d %6d\n", rollCount, die1, die2, die3, sum);

                if(die1 == die2 && die2 == die3)
                {
                    triples = true;
                    System.out.println("\nTriple rolled. Stopping.");
                }
                rollCount++;
            }

            validInput = false;

            while(!validInput)
            {
                System.out.print("\nPlay again? (Y/N): ");
                again = in.nextLine();

                if(again.equalsIgnoreCase("Y") || again.equalsIgnoreCase("N"))
                {
                    validInput = true;
                }
                else
                {
                    String trash = again;
                    System.out.println("You did not make a valid selection, you entered: \"" + trash + "\" Please enter Y or N.");
                }
            }
        }
    }
}