import java.util.InputMismatchException;
import java.util.Scanner;

public class EjercicioTwelve {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numTabla= 1;
        int num;
        int numResultado ;
        try {
            System.out.println("INGRESE UN NUMERO POSITIVO PARA VER SU TABLA DE MULTIPLICAR");
            num = scanner.nextInt();
            if (num<0) {
                System.out.println("NUMERO INVALIDO EJECUTE EN NUMERO NUEVAMENTE");
            } else {
                for (int i=1; i<=10 ; i++) {
                    numResultado=num*i;
                    System.out.println( num + " X " + i + " = " + numResultado);
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("DATO INVALIDO EJECUTE EL PROGRAMA NUEVAMENTE");
        }

    }
}