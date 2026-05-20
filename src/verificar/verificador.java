package verificar;

import java.util.Scanner;

public class verificador {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Olá, vamos verificar qual dos dois numeros são maiores? Digite o primeiro numero:");
        int numero1 = scanner.nextInt();

        System.out.println("Agora digite o segundo numero:");
        int numero2 = scanner.nextInt();

        if (numero1 > numero2) {
            System.out.println("O maior número é o " + numero1 + " !");
        } else if (numero1 < numero2) {
            System.out.println("O maior número é o  " + numero2 + " !" );
        } else {
            System.out.println("Os dois números são iguais!");
        }
    }
}