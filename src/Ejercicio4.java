import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numeroPais;
        String gentilicio;
        System.out.println("ingrese el numero de pais (1: Colombia/ 2: Venezuela/ 3: Brasil/ 4: Ecuador/ 5: Perú/ 6: Bolivia/ 7: Chile/ 8: Argentina/ 9: Uruguay/ 10: Paraguay): ");
        numeroPais = sc.nextInt();
        switch (numeroPais) {
            case 1:
                gentilicio = "Colombiano parcero";
                System.out.println("a las personas de este pais les puedes decir " + gentilicio);
                break;
            case 2:
                gentilicio = "Venezolano chamo";
                System.out.println("a las personas de este pais les decir " + gentilicio);
                break;
            case 3:
                gentilicio = "brasileiro";
                System.out.println("a las personas de este pais les decir " + gentilicio);
                break;
            case 4:
                gentilicio = "ecuatoriano pe";
                System.out.println("a las personas de este pais les decir " + gentilicio);
                break;
            case 5:
                gentilicio = "peruano pe";
                System.out.println("a las personas de este pais les decir " + gentilicio);
                break;
            case 6:
                gentilicio = "Boliviano";
                System.out.println("a las personas de este pais les decir " + gentilicio);
                break;
            case 7:
                gentilicio = "chileno";
                System.out.println("a las personas de este pais les decir " + gentilicio);
                break;
            case 8:
                gentilicio = "che argentino";
                System.out.println("a las personas de este pais les decir " + gentilicio);
                break;
            case 9:
                gentilicio = "uruguayo";
                System.out.println("a las personas de este pais les decir " + gentilicio);
                break;
            case 10:
                gentilicio = "paraguayo";
                System.out.println("a las personas de este pais les decir " + gentilicio);
                break;
            default:
                System.out.println("no es un numero de pais");
        }
    }
}
