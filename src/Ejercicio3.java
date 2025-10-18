import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numeroCentenas;
        int numeroDecenas;
        int numeroUnidades;
        String centenas = "";
        String decenas = "";
        String unidades = "";
        System.out.println("Ingrese tres números entre el 0 y 9 (centenas, decenas, unidades):");
        numeroCentenas = sc.nextInt();
        numeroDecenas = sc.nextInt();
        numeroUnidades = sc.nextInt();

        if (numeroCentenas == 1) centenas = "Cien";
        else if (numeroCentenas == 2) centenas = "Doscientos";
        else if (numeroCentenas == 3) centenas = "Trescientos";
        else if (numeroCentenas == 4) centenas = "Cuatrocientos";
        else if (numeroCentenas == 5) centenas = "Quinientos";
        else if (numeroCentenas == 6) centenas = "Seiscientos";
        else if (numeroCentenas == 7) centenas = "Setecientos";
        else if (numeroCentenas == 8) centenas = "Ochocientos";
        else if (numeroCentenas == 9) centenas = "Novecientos";

        if (numeroDecenas == 1) decenas = "Diez";
        else if (numeroDecenas == 2) decenas = "Veinte";
        else if (numeroDecenas == 3) decenas = "Treinta";
        else if (numeroDecenas == 4) decenas = "Cuarenta";
        else if (numeroDecenas == 5) decenas = "Cincuenta";
        else if (numeroDecenas == 6) decenas = "Sesenta";
        else if (numeroDecenas == 7) decenas = "Setenta";
        else if (numeroDecenas == 8) decenas = "Ochenta";
        else if (numeroDecenas == 9) decenas = "Noventa";

        if (numeroUnidades == 1) unidades = "Uno";
        else if (numeroUnidades == 2) unidades = "Dos";
        else if (numeroUnidades == 3) unidades = "Tres";
        else if (numeroUnidades == 4) unidades = "Cuatro";
        else if (numeroUnidades == 5) unidades = "Cinco";
        else if (numeroUnidades == 6) unidades = "Seis";
        else if (numeroUnidades == 7) unidades = "Siete";
        else if (numeroUnidades == 8) unidades = "Ocho";
        else if (numeroUnidades == 9) unidades = "Nueve";

        System.out.println(centenas + " " + decenas + " y " + unidades);

    }
}
