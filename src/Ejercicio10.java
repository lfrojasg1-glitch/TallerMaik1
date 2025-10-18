import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int totalSumaNumerosImpares = 0;

        System.out.println("ingrese un numero natural");
        numero = sc.nextInt();

        for (int i = 1; i < numero; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
                totalSumaNumerosImpares = totalSumaNumerosImpares + i;
            }
        }
        System.out.println("la suma de los impares es: " + totalSumaNumerosImpares);
    }
}
