package bucle_for;
import java.util.Scanner;

public class Ejercicio_10
{
    public static void ejercicio10()
    {
        Scanner scanner = new Scanner(System.in);
        int altura;

        do
        {
            System.out.print("Introduce la altura de la pirámide: ");

            if (scanner.hasNextInt())
            {
                altura = scanner.nextInt();
            }
            else
            {
                altura = 0;
            }
        } while (altura <= 0);

        System.out.println("\nPirámide de altura " + altura + ":");

        for (int i = 1; i <= altura; i++)
        {

            for (int j = 1; j <= altura - i; j++)
            {
                System.out.print(" ");
            }

            for (int k = 1; k <= (2 * i - 1); k++)
            {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
