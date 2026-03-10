public class Main {
    public static void main(String[] args)
    {
        for (int a=0; a <=30; a++)
        {
            System.out.println(a);
        }

        System.out.printf("\n");

        for (int b=30; b >=0; b--)
        {
            System.out.println(b);
        }

        System.out.printf("\n");

        for (int c = 0; c <= 18; c=c+3)
        {
            System.out.println(c);
        }

        System.out.printf("\n");

        for (int d = 10; d >= 0; d=d-2)
        {
            System.out.println(d);
        }

        System.out.printf("\n");

        for(int row = 1; row <= 5; row++) // Task 5: Increasing columns per row
        {
            System.out.print("*");
            for (int col = 1; col <= row; col++)
            {
                System.out.printf("*");
            }
            System.out.println();
        }

        System.out.printf("\n");

        for(int row = 5; row >= 1; row--) // Task 6: Decreasing columns per row
        {
            for(int col = 1; col <= row; col++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.printf("\n");

        for(int row = 1; row <= 5; row++) // Task 7: 5x5 block of *s
        {
            System.out.print("*");
            for (int col = 1; col <= 4; col++)
            {
                System.out.printf("*");
            }
            System.out.println();
        }

        System.out.printf("\n");






    }
}


