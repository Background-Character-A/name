import java.util.Scanner;
public class XandN 
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double n = input.nextInt();
        System.out.print("Enter another number: ");
        int x = input.nextInt();
        for (int i = 1; i <= n; i++) 
        {
            if (i % x == 0) 
            {
                System.out.print("X ");
            } 
            else 
            {
                System.out.print(i + " ");
            }
        }
    }
}
