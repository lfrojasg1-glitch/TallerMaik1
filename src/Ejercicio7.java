import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        System.out.println("Introduce un numero natural");
        numero = sc.nextInt();
        for (int i = 1; i <= numero; i++) {
                System.out.println("Los naturales antes de este numero son " + i);
            }

        }
    }

