import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int diaDeCumple;
        int mesDeCumple;
        String mes = "";
        System.out.println("ingrese el dia del cumpleaños");
        diaDeCumple = sc.nextInt();
        System.out.println("ingrese el mes del cumpleaños");
        mesDeCumple = sc.nextInt();
        switch (mesDeCumple) {
            case 1:
                mesDeCumple = 1;
                mes = "enero";
                System.out.println("la fecha de cumple es : " + mes + diaDeCumple);
                break;
            case 2:
                mesDeCumple = 2;
                mes = "febrero";
                System.out.println("la fecha de cumple es : " + mes + diaDeCumple);
                break;
            case 3:
                mesDeCumple = 3;
                mes = "marzo";
                System.out.println("la fecha de cumple es : " + mes + diaDeCumple);
                break;
            case 4:
                mesDeCumple = 4;
                mes = "abril";
                System.out.println("la fecha de cumple es : " + mes + diaDeCumple);
                break;
            case 5:
                mesDeCumple = 5;
                mes = "mayo";
                System.out.println("la fecha de cumple es : " + mes + diaDeCumple);
                break;
            case 6:
                mesDeCumple = 6;
                mes = "junio";
                System.out.println("la fecha de cumple es : " + mes + diaDeCumple);
                break;
            case 7:
                mesDeCumple = 7;
                mes = "julio";
                System.out.println("la fecha de cumple es : " + mes + diaDeCumple);
                break;
            case 8:
                mesDeCumple = 8;
                mes = "agosto";
                System.out.println("la fecha de cumple es : " + mes + diaDeCumple);
                break;
            case 9:
                mesDeCumple = 9;
                mes = "septiembre";
                System.out.println("la fecha de cumple es : " + mes + diaDeCumple);
                break;
            case 10:
                mesDeCumple = 10;
                mes = "octubre";
                System.out.println("la fecha de cumple es : " + mes + diaDeCumple);
                break;
            case 11:
                mesDeCumple = 11;
                mes = "novembre";
                System.out.println("la fecha de cumple es : " + mes + diaDeCumple);
                break;
            case 12:
                mesDeCumple = 12;
                mes = "diciembre";
                System.out.println("la fecha de cumple es : " + mes + diaDeCumple);
                break;
            default:
                System.out.println("invalido");
        }
    }
}
