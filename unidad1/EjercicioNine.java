
public class EjercicioNine {

    public static void main(String[] args) {
        byte i;
        byte contNumPares = 0;
        int validadorPar =0 ;
        for (i=1;i<=100;i++) {
            validadorPar = i%2;
            if (validadorPar==0) {
                contNumPares++;
            }
     
        }

        System.out.println("DEL 1 AL 100 HAY "  +contNumPares + " NUMEROS PARES");
        
        



    }



}