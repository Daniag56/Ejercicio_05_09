import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Ingrese un numero por teclado");
            long num = sc.nextLong();

            int contador = 0;

            if (num == 0) {
                contador = 1;
            }else{
                while (num != 0) {
                    num /= 10;
                    contador ++;
                }
            }
            System.out.println("El número tiene " + contador + " dígitos.");
            sc.close();
        }
    }
}
