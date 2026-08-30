import java.net.Socket;
import java.util.InputMismatchException;
import java.util.Scanner;
public class EjercicioTen {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numA;
        int numB;
        byte opcionMenu;
        int resultado;
        double resultadoDivision;
        boolean isMenuActive = true;
        while (isMenuActive) {
            try {
            System.out.println("BIENVENIDO A LA CALCULADOR");
            System.out.println("OPCION 1 SUMAR");
            System.out.println("OPCION 2 RESTAR");
            System.out.println("OPCION 3 MULTIPLICAR");
            System.out.println("OPCION 4 DIVISION");
            System.out.println("OPCION 5 SALIR");
            opcionMenu = scanner.nextByte();

            switch (opcionMenu) {
                case 1:
                    System.out.println("INGRESO A LA SUMA DE DOS NUMEROS ");
                    System.out.println("INGRESE UN NUMERO A ");
                    numA = scanner.nextInt();
                    System.out.println("INGRESE UN NUMERO B");
                    numB =scanner.nextInt();
                    resultado = numA+numB;
                    System.out.println("LA SUMA DEL NUMERO A Y B = " + resultado);
                    break;
                case 2:
                    System.out.println("INGRESO A LA RESTA DE DOS NUMEROS ");
                    System.out.println("INGRESE UN NUMERO A ");
                    numA = scanner.nextInt();
                    System.out.println("INGRESE UN NUMERO B");
                    numB =scanner.nextInt();
                    resultado = numA-numB;
                    System.out.println("LA RESTA DEL NUMERO A Y B = " + resultado);
                    break;
                case 3: 
                    System.out.println("INGRESO A LA MULTIPLICACION DE DOS NUMEROS ");
                    System.out.println("INGRESE UN NUMERO A ");
                    numA = scanner.nextInt();
                    System.out.println("INGRESE UN NUMERO B");
                    numB =scanner.nextInt();
                    resultado = numA*numB;
                    System.out.println("LA MULTIPLICACION DEL NUMERO A Y B = " + resultado);
                    break;
                case 4: 
                    System.out.println("INGRESO A LA DIVISION DE DOS NUMEROS ");
                    System.out.println("INGRESE UN NUMERO A ");
                    numA = scanner.nextInt();
                    System.out.println("INGRESE UN NUMERO B");
                    numB =scanner.nextInt();
                    resultadoDivision = (double) numA/numB;
                    System.out.println("LA DIVISON DEL NUMERO A Y B = " + resultadoDivision);
                    break;
                case 5: 
                    System.out.println("SALISTE DEL SISTEMA......");
                    isMenuActive=false;
                    break;
                default:
                    System.out.println("nuemero no valido");
                    break;
            }
            } catch (InputMismatchException e) {
                System.out.print("ERROR DATO INVALIDO");
                scanner.nextLine();
        }   
        }
        
        
    }
}