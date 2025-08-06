package EX17;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int X;

        System.out.print("Digite um numero: ");
        X = entrada.nextInt();

        for(int i=X-1; i>1; i--){

            X *= i;

        }

        System.out.printf("Fatorial: %d\n", X);

    }

}
