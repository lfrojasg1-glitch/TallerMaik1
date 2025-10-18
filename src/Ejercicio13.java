import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int resultadoSuma = 0;
        int numeroLimiteDeSerie = 0;
        System.out.println("ingrese el numero limite de la serie");
        numeroLimiteDeSerie = sc.nextInt();
        for (int i = 1; i <= numeroLimiteDeSerie; i++) {
            if (i % 2 != 0) {
                System.out.println(" + " + i);
                resultadoSuma += i;
            } else {
                System.out.println(" -" + i);
                resultadoSuma -= i;
            }
        }
        System.out.println("el resultado es: " + resultadoSuma);
    }
}