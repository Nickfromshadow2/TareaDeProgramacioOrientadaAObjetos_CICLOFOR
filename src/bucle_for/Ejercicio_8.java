package bucle_for;
import java.util.Scanner;

public class Ejercicio_8
{
    public static void ejercicio8()
    {

        System.out.print("Introduce una palabra: ");
        Scanner scanner = new Scanner(System.in);
        String palabraorig = scanner.nextLine();

        int tamanio = palabraorig.length();
        String palabrareves = "";

        for (int i = tamanio - 1; i >= 0; i--) {
            palabrareves += palabraorig.charAt(i);
        }

        System.out.println("Palabra al reves: " + palabrareves);
    }
}
