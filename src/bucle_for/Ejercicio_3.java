package bucle_for;

import java.util.Scanner;

public class Ejercicio_3
{
    public static void ejercicio3()
    {
        System.out.println("Ingrese el numero de la tabla de multiplicar que desee");
        Scanner num = new Scanner(System.in);
        int num1 = num.nextInt();

        System.out.println("\tLa tabla seleccionada es: " + num1+ "\n");

        for (int i = 1; i < 10; i++)
        {
            System.out.println( + num1 + " x " + i + " = " + (num1*i));
        }
    }
}
