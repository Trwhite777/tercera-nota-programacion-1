import java.util.Scanner;

public class EjercicioThree {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Operaciones basicas en Numero A y Numero B ");
        System.out.println("INGRESE UN NUMERO A");
        int numA = scanner.nextInt();
        System.out.println("INGRESE UN NUMERO B");
        int numB = scanner.nextInt();

        int numSuma = numA+numB;
        System.out.println("LA SUMA = " + numSuma);
        int numResta = numA-numB;
        System.out.println("LA RESTA =  " + numResta);
        double numDivision = numA/numB;
        System.out.println("LA DIVISION = " + numDivision);
        int numMultiplicacion = numA*numB;
        System.out.println("LA MULTIPLICACION = " + numMultiplicacion);
        int numModulo = numA%numB;
        System.out.println("EL MODULO = " + numModulo);

    }
}