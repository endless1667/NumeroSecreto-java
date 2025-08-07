import java.util.Scanner;
import java.util.Random;

public class NumeroSecreto {
    public static void main(String[] args) {
        try (Scanner Scanner = new Scanner(System.in)) { // Scanner para entrada de dados
            int  numeroGerado = new Random().nextInt(1, 100); // Gera um número aleatório entre 1 e 100
            int tentativas = 0; // Contador de tentativas
            int resposta = 0; // Variável para armazenar a resposta do usuário

            while (tentativas < 5) { // Loop para permitir até 5 tentativas
                System.out.println("advinhe o numero entre 1 e 100:");
                resposta = Scanner.nextInt(); // Lê a resposta do usuário
                tentativas++; // Incrementa o contador de tentativas

            if (resposta == numeroGerado) { // Verifica se a resposta está correta
                System.out.println("parabens! voce advinhou o numero em " + tentativas + " tentativas.");
                break; // Sai do loop se o número foi adivinhado
            } else if (resposta < numeroGerado) { // Verifica se a resposta é menor que o número gerado
                System.out.println("tente um numero maior."); // Sugere um número maior se a resposta for menor que o número gerado
            } else {
                System.out.println("tente um numero menor."); // Sugere um número menor se a resposta for maior que o número gerado
            }
                
            }
            if (tentativas == 5) { // Verifica se o usuário esgotou as tentativas
                System.out.println("voce nao conseguio advinhar em  " + tentativas + " tentativas, o numero era " + numeroGerado);
            }
        }
    }
}
