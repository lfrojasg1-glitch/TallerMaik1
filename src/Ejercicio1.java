import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total = 0;
        int cantidadFlores;
        String tipoFlores;
        double cobroPorFlor;
        System.out.println("Ingrese el tipo de flores (rosas/claveles blancos/ claveles de otro color/ rosas de otro color): ");
        tipoFlores = sc.nextLine();
        System.out.println("ingrese la cantidad de flores que desea comprar: ");
        cantidadFlores = sc.nextInt();
        if (tipoFlores.equals("rosas") && cantidadFlores <= 12) {
            cobroPorFlor = 1250;
            total = cantidadFlores * cobroPorFlor;
            System.out.println("el total por este ramo de rosas es de: " + total);
        }  else if (tipoFlores.equals("rosas") && cantidadFlores > 12){
            cobroPorFlor = 1100;
            total = cantidadFlores * cobroPorFlor;
            System.out.println("el total por este ramo de rosas es de: " + total);
        } else if (tipoFlores.equals("rosas de otro color") && cantidadFlores >= 1) {
            cobroPorFlor = 1205;
            total = cantidadFlores * cobroPorFlor;
            System.out.println("el total por este ramo de rosas es de: " + total);
        } else if (tipoFlores.equals("claveles blancos") && cantidadFlores <= 12) {
            cobroPorFlor = 1050;
            total = cantidadFlores * cobroPorFlor;
            System.out.println("el total por este ramo de claveles blancos es de: " + total);
        } else if (tipoFlores.equals("claveles blancos") && cantidadFlores > 12) {
            cobroPorFlor = 1000;
            total = cantidadFlores * cobroPorFlor;
            System.out.println("el total por este ramo de claveles blancos es de: " + total);
        } else if (tipoFlores.equals("claveles de otro color") && cantidadFlores >= 1) {
            cobroPorFlor = 1200;
            total = cantidadFlores * cobroPorFlor;
            System.out.println("el total por este ramo de claveles de otros colores es de: " + total);
        }
    }
}
