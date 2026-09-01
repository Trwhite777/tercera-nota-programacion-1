import java.util.InputMismatchException;
import java.util.Scanner;

public class EjercicioFive {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numSalarioMensual;
        int dineroRetiroSemanal;
        byte cantidadDeSemanasAMes = 4;
        try {
           System.out.println(" Cuanta cantidad de dinero fija gana al mes?");
           numSalarioMensual = scanner.nextInt();
           while (numSalarioMensual<0) {
               System.out.println("Numero no valido intente nuevamente");
               numSalarioMensual = scanner.nextInt();
           }
           System.out.println("Cuantas dinero retira por semana?");
           dineroRetiroSemanal = scanner.nextInt();
            while (dineroRetiroSemanal<0) {
                System.out.println("Numero no valido intente nuevamente");
                numSalarioMensual = scanner.nextInt();
           }
           System.out.println("Calculando.....");
           dineroRetiroSemanal = numSalarioMensual-(dineroRetiroSemanal*4);
           System.out.printf("Cantidad de dinero le sobra " + dineroRetiroSemanal  + " Retirando " + dineroRetiroSemanal +  "  A la semana" );
        } catch (InputMismatchException e) {
            System.out.print("dato invalido intente nuevamente");
            scanner.nextLine();
        }
       
    }//cierre main



}//ciere clase