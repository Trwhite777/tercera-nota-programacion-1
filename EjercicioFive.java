import java.util.Scanner;

public class EjercicioFive {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Cuanta cantidad de dinero fija gana al mes?");
        final int numSalarioMensual = scanner.nextInt();
        System.out.println("Cuantas veces retira por semana?");
        byte numRetiroSemanal = scanner.nextByte();
        final byte CANTIDAD_SEMANAS_EN_UN_MES = 4;
        int cantidadRetiroSemanal = (numSalarioMensual/CANTIDAD_SEMANAS_EN_UN_MES)/(numRetiroSemanal); 
        System.out.println("Calculando.....");
        System.out.println("Cantidad de dinero que puede retirar " + cantidadRetiroSemanal + " Retirando " + numRetiroSemanal +" Veces A la semana" ) ;
    }
}