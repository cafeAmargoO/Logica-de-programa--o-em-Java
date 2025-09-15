package c_ExerciciosLoopWhile;
import java.util.Scanner;
public class SenhaDois {
    public static void main(String[] args){
        // 1 - definição de variáveis;

        Scanner text = new Scanner(System.in);
        String nome = "adm1";
        String senha = "adm1123";
        String digit = "";
        int inicio = 0;
        final int fim = 3;

        // 2 - loop While;

        while(!digit.equals(senha) && inicio < fim){
            System.out.println("senha>>:");
            digit = text.nextLine();
            inicio++;

            // 3 - condição caso a primeira ou segunda condição do loop seja False;
            // 3.0 - caso seja False, mantém o programa rodando até a variável[fim](3);

            if (!digit.equals(senha)){
                System.out.println("senha incorreta, "+inicio+" tentativas restantes");
                System.out.println("max tentativas: "+fim);
            }
            // 4 - condição caso a primeira ou segunda condição do loop seja True;
        if(digit.equals(senha)){
            System.out.println("@>>:");
        }else{
            System.out.print(">>:@bloqueado");
        }
        }
    }
}
