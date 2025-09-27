package bucle_for;

import java.util.Scanner;

public class Ejercicio_5
{
    public static void ejercicio5()
    {
        System.out.println("ingrese un numero: ");
        Scanner num = new Scanner(System.in);
        int numero = num.nextInt();

        int fact=1;
        String proceso = numero + "! = ";

        for(int i = numero; i >= 1; i--)
        {
            fact *= i;
            proceso += i;
            if (i > 1)
                proceso += " x ";
        }

        System.out.println(proceso += " = " + fact);
    }
}
