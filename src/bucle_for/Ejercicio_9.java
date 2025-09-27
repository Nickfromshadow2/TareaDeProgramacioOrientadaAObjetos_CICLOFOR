package bucle_for;

public class Ejercicio_9
{
    public static void ejercicio9()
    {
        System.out.println("Los numeros divisores del 1 al 100 son: ");
        for (int i = 2; i <= 100; i++)
        {
            int divisores = 0;

            for (int j = 2; j * j <= i; j++)
            {
                if (i % j == 0)
                {
                    divisores++;
                }
            }

            if (divisores == 0)
            {
                System.out.print(i + ",");
            }
        }
        System.out.println();
    }

}
