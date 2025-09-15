// importo biblioteca que faz a iteração do usuário com o software
import java.util.Scanner;

public class RecebendoDados {
    public static void main(String[] args)
    {
        // recebo string
        Scanner teclado = new Scanner(System.in);  // 1.declaro variável que será utilizada
        System.out.print("Digite seu nome:"); // 2.print
        String nome = teclado.nextLine(); // 3.declaro seu tipo
        // recebo valor inteiro
        System.out.print("Digite sua idade:");
        // declaro variável
        int idade = teclado.nextInt();


        System.out.println(" Olá " +nome + " Sua idade é " +idade);
    }
}
