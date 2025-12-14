import java.util.Scanner;
public class square
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        int upperlimit;
        System.out.print("Upper limit: ");
        upperlimit = input.nextInt();
        for (int i = 1; i <= upperlimit; i++) 
        {
            System.out.println("Square is " + i * (i+1) * (2 * i + 1) / 6);;
        }
        for (int i = 1; i <= upperlimit; i++) 
        {
            System.out.println("Cube is " + (i * i) * ((i + 1) * (i + 1)) / 4);
        }
        input.close();
    }

}