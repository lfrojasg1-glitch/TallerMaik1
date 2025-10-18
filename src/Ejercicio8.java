import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int totalSumaNumeros = 0;

        System.out.println("ingrese un numero natural");
        numero = sc.nextInt();

        for (int i = 1; i <= numero; i++) {
            totalSumaNumeros = totalSumaNumeros + i;
        }

        System.out.println("el total de la suma es: " + totalSumaNumeros);
    }
}
