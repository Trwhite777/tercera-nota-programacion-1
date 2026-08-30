import java.util.InputMismatchException;
import java.util.Scanner;

public class EjercicioThirteen {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeroOperados = new int[6] ; 
        byte contNum = 1;
        byte promedioArreglo = 5;       
        for (int i=0; i<5 ; i++) {
            while (true) {
                 try {
                 System.out.println("INGRESE EL NUMERO " + contNum);
                 numeroOperados[i]= scanner.nextInt();
                 numeroOperados[5]+=numeroOperados[i];
                 contNum++;
                 break;
                 } catch (InputMismatchException e) {
                 System.out.print("NUEVAMENTE ");
                 scanner.nextLine();
                }   
            }
        }
        System.out.println("LA SUMA DE LOS NUMEROS = " + numeroOperados[5]);
        numeroOperados[5]/=promedioArreglo;
        System.out.println("EL PROMEDIO DE LOS NUMEROS = " + numeroOperados[5]);
}

}