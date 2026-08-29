import java.util.InputMismatchException;
import java.util.Scanner;

public class EjercicioFour {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("BIENVENIDO A LA TIENDA SIN ROPA");
        System.out.println("TENEMOS UN DESCUENTO POR CADA PRENDA DEL 15%");
        final byte PRECIOCAMISA = 25;
        final byte PRECIOPANTALON = 30;
        double precioTotal;
        byte opcionMenu;
        boolean isDescotadorPrimeraCamisa = false;
        final double precioDescuentadoPrimeracamisa =1.0625;
        short cantidad;
        short cantidadCamisas = 0;
        short cantidadPantalones = 0;
        final double DESCUNETO15 = 0.15;
        boolean isShopping = true;
        // contadorPrendas se va encargar se hacerle seguimiento que si ya la persona selecciono la cantidad de ropa no pueda salir directamente del sistema hasta que revise su factura
        int contadorPrendas = 0;
        while (isShopping) {
            System.out.println("===============================");
            System.out.println("QUE ARTICULOS DESESAS HACER?");
            System.out.println("OPCION 1 : AÑADIR CAMISAS");
            System.out.println("OPCION 2 : AÑADIR PANTALONES");
            System.out.println("OPCION 3 : GENERAR FACTURA");
            System.out.println("OPCION 4 : SALIR");
            System.out.println("===============================");
            try {
                 opcionMenu = scanner.nextByte();
                    switch (opcionMenu) {
                      case 1:
                             System.out.println("INGRESE LA CANTIDAD DE CAMISAS");
                             cantidad = scanner.nextShort();
                             if (cantidad<0) {
                                System.out.println("NO PUEDEN SER CANTIDADES NEGATIVAS");
                                System.out.println("INGRESE NUEVAMENTE");
                              break;
                              }
                             System.out.println("Guardado....");
                             cantidadCamisas+=cantidad;
                             contadorPrendas++;
                             if (cantidadCamisas>=2) {
                                System.out.println("ENBUENAHORA GANAS UN DESCUENTO DEL 5% ADICIONAL SOBRE EL PRECIO DESCONTADO DE LA PRIMERA CAMISA");
                                isDescotadorPrimeraCamisa=true;
                              }
                              break;
                      case 2: {
                            System.out.println("INGRESE LA CANTIDAD DE PANTALONES");
                            cantidad = scanner.nextShort();
                            if (cantidad<0) {
                               System.out.println("NO PUEDEN SER CANTIDADES NEGATIVAS");
                               System.out.println("INGRESE NUEVAMENTE");
                                break;
                            }   
                            System.out.println("Guardado....");
                            cantidadPantalones+=cantidad;
                            contadorPrendas+=cantidad;
                            break;
                            }
                      case 3: {
                            System.out.println("GENERANDO FACTURA .....");
                            System.out.println("Cantidad De Pantalones Comprado = " + cantidadPantalones);
                            System.out.println("Cantidad De Camisas Comprado = " + cantidadCamisas);
                            System.out.println("Cantidad de prendaas = " + contadorPrendas);
                            precioTotal=((cantidadPantalones*PRECIOPANTALON)+(cantidadCamisas*PRECIOCAMISA));
                            precioTotal-=(precioTotal*DESCUNETO15);
                            if (isDescotadorPrimeraCamisa=true) {
                                precioTotal-=precioDescuentadoPrimeracamisa;
                            }
                            System.out.println("TOTAL A PAGAR = " + precioTotal);
                            contadorPrendas=0; 
                            break;
                        }
                      case 4: {
                            if (contadorPrendas>0) {
                                System.out.println("NO SEA RATA Y PAGUE PRIMERO");
                                break;
                            } else {
                                System.out.println("SALISTE DEL SISTEMA.....");
                                isShopping=false;
                                break;
                            }
                        }
                        default:
                        System.out.println("DATO INVALIDO INGRESE NUEVAMENTE");
                    }
                } catch (InputMismatchException e) {
                System.out.println("DATO INVALIDO INGRESE DE NUEVO");
                scanner.nextLine();
            }
        }

    }
}