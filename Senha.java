package c_ExerciciosLoopWhile;
import java.util.Scanner; // importo input
public class Senha {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in); // começo input
        String senha = "adm123"; // variável que recebe a senha;
        String senhaDigit = "";  // variável de iteração
        String nome = "adm";
        int tentativas = 0; // início
        final int max_tnt = 3; // [fim] sintaxe:final - torna variável inalterável;

        while(!senhaDigit.equals(senha) && tentativas < max_tnt){
            System.out.println("Senha: ");
            senhaDigit = teclado.nextLine();
            tentativas++;

            if (!senhaDigit.equals(senha)){
                System.out.println("Senha incorreta! Tentativa " + tentativas + " de " + max_tnt);
            }

        if(senhaDigit.equals(senha)){
            System.out.println(">>:");
        } else {
            System.out.println("Número máximo de tentativas atingido! Usuário bloqueado.");
        }

        }
    }
}

/*
    --= LEITURA DO CÓDIGO =--

 1 - Definição de variáveis:
*    - tipo: String / senha: variável que será comparada com a variável [senhaDigit];
*    - tipo: Inteiro / tentativas: será utilizada como inicializador do loop;
*    - tipo: Inteiro / max_tnt: será utilizado como limite máximo de iterações com o loop;
*
*  2 - Loop while:
*    - leitura do loop:>>
*      while(enquanto [senhaDigit] não for igual a senha e(&&) [tentativas] não chegar em [max_tnt]{
*            run>>: Rode o loop;
*            tentativas++; - Esta iteração é necessária para percorrer o loop até seu limite.}
*            enquanto não chegar ao final conte(tentativas+1+1 e etc...).
*
*  3 - Condições:
*    [primeira condição]{
*     Se [senhaDigit] não for igual a senha;
*     irá exibir o número de tentativas e o máximo de tentativas;}
*
*    [senha condição]{
*     Se [senhaDigit] for igual a senha, o loop encerra e esté bloco é chamado fora dele}
*     [senão da segunda condição] { usuário bloqueado } */
