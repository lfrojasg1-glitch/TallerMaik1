import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int totalSumaNumerosPares = 0;

        System.out.println("ingrese un numero natural");
        numero = sc.nextInt();

        for (int i = 1; i < numero; i++) {
            if (i % 2 == 0) {
                totalSumaNumerosPares = totalSumaNumerosPares + i;
            }
        }

        System.out.println(totalSumaNumerosPares);
    }
}
