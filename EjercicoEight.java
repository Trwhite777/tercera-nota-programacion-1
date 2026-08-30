import java.util.InputMismatchException;
import java.util.Scanner;

public class EjercicoEight {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numComparador = new int[4];
        byte i;
        byte contNum = 1;
        byte j;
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
        for (i=0;i<3;i++) {
            for (j=1;j<3;j++) {
                if (numComparador[i]<numComparador[j]) {
                    numComparador[3]=numComparador[j];
                }
                // El elfe no es necesario por que el ciclo sigue y pasa a la siguiente condicion
                // lo realize asi por que me parece mas optimo que andar anidando if-elfe 
            }
        }
        System.out.println("El numero mayor es = " + numComparador[3]);
    }


    
}