import java.util.InputMismatchException;
import java.util.Scanner;

public class EjercicioSix {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numMedia = new int[4];
        byte i;
        byte contNum = 1;
        byte promedio3 = 3;
        for (i=0;i<3;i++) {
            while (true) {
                 try {
                 System.out.println("Ingrese el numero " + contNum);
                 numMedia[i] = scanner.nextInt();
                 numMedia[3]+= numMedia[i];
                 contNum++;
                 break;
            } catch (InputMismatchException e) {
                System.out.print("nuevamente ");
                scanner.nextLine();
            }   
            }
        }
        numMedia[3]/=promedio3;
        System.out.println("La media o promedio de los tres numeros  = " + numMedia[3]);
    }
}