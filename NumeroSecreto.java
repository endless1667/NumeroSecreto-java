import java.util.Scanner;
import java.util.Random;

public class NumeroSecreto {
    public static void main(String[] args) {
        try (Scanner Scanner = new Scanner(System.in)) {
            int  numeroGerado = new Random().nextInt(1, 100);
            int tentativas = 0;
            int resposta = 0;

            while (tentativas < 5) {
                System.out.println("advinhe o numero entre 1 e 100:");
                resposta = Scanner.nextInt();
                tentativas++;

            if (resposta == numeroGerado) {
                System.out.println("parabens! voce advinhou o numero em " + tentativas + " tentativas.");
                break;
            } else if (resposta < numeroGerado) {
                System.out.println("tente um numero maior.");
            } else {
                System.out.println("tente um numero menor.");
            }
                
            }
            if (tentativas == 5) {
                System.out.println("voce nao conseguio advinhar em  " + tentativas + " o numero era " + numeroGerado);
            }
        }
    }
}
