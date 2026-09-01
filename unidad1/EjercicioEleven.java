import java.util.InputMismatchException;
import java.util.Scanner;

public class EjercicioEleven {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numFactorial= 1;
        int num;
        int i = 1;
        try {
            System.out.println("INGRESE UN NUMERO POSITIVO PARA VER SU FACTORIAL");
            num = scanner.nextInt();
            if (num<0) {
                System.out.println("NUMERO INVALIDO EJECUTE EN NUMERO NUEVAMENTE");
            } else {
                while (i<=num) {
                    numFactorial*=i;
                    i++;
                }
                System.out.println("FACTORIAL = " + numFactorial);
            }
        } catch (InputMismatchException e) {
            System.out.println("DATO INVALIDO EJECUTE EL PROGRAMA NUEVAMENTE");
        }


    }
}