import java.util.InputMismatchException;
import java.util.Scanner;

public class EjercicioSeven {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numComparador = new int[3];
        byte i;
        byte contNum = 1;
        for (i=0;i<3;i++) {
            while (true) {
                 try {
                 System.out.println("Ingrese el numero " + contNum);
                 numComparador[i] = scanner.nextInt();
                 contNum++;
                 break;
            } catch (InputMismatchException e) {
                  System.out.print("nuevamente ");
                  scanner.nextLine();
            }   
            }
        }
            if (numComparador[0]>numComparador[1]) {
                System.out.println("El numero 1 es mayor Que el numero 2");
            } else {
                System.out.println("El numero 1 no es  mayor que el numero 2");
            }

            if (numComparador[0]<numComparador[2]) {
                System.out.println("El numero 1 es menor que el numero 3");
            } else {
                System.out.println("El numero 1 no es menor que el numero 3");
            }
        
    }
}