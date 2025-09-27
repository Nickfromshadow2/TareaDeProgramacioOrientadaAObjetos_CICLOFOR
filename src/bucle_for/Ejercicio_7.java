package bucle_for;
import java.util.Scanner;

public class Ejercicio_7
{

    public static void ejercicio7()
    {
        System.out.print("ingrese un número entero para contar sus múltiplos: ");
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        scanner.close();

        int multi = 0;

        for (int i = 1; i <= 100; i++)
        {
            if (i % n == 0)
            {
                multi++;
            }
        }

        System.out.println("En el numero: " + n);
        System.out.println("Hay " + multi + " multiplos entre 1 y 100.");
    }
}