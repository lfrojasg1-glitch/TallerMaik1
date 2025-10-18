import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numeroMes;
        System.out.println("Ingrese el numero del mes: ");
        numeroMes = sc.nextInt();
        if (numeroMes == 1){
            System.out.println("El mes ingresado es enero");
        } else if (numeroMes == 2) {
            System.out.println("El mes ingresado es febrero");
        } else if (numeroMes == 3) {
            System.out.println("El mes ingresado es marzo");
        }  else if (numeroMes == 4) {
            System.out.println("El mes ingresado es abril");
        }  else if (numeroMes == 5) {
            System.out.println("El mes ingresado es mayo");
        }   else if (numeroMes == 6) {
            System.out.println("El mes ingresado es junio");
        } else if (numeroMes == 7) {
            System.out.println("El mes ingresado es julio");
        } else if (numeroMes == 8) {
            System.out.println("El mes ingresado es agosto");
        } else if (numeroMes == 9) {
            System.out.println("El mes ingresado es septembre");
        }  else if (numeroMes == 10) {
            System.out.println("El mes ingresado es octubre");
        }  else if (numeroMes == 11) {
            System.out.println("El mes ingresado es novembre");
        }  else if (numeroMes == 12) {
            System.out.println("El mes ingresado es diciembre");
        }
    }
}
