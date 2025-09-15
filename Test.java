package c_ExerciciosLoopWhile;
import java.util.Scanner;
public class Test {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        boolean loop = true;
        String aluno = "José";
        while (loop){
            System.out.println("Aluno: "+aluno);
            System.out.println("(1) - add nota");
            System.out.println("(0) - Encerrar");
            int user = teclado.nextInt();

            if (user == 1){

                System.out.println("add nota 1: ");
                double nota = teclado.nextDouble();
                System.out.println("add nota 2: ");
                double nota2 = teclado.nextDouble();
                System.out.println("add nota 3: ");
                double nota3 = teclado.nextDouble();
                System.out.println("add nota 4: ");
                double nota4 = teclado.nextDouble();
                // calc media
                double media = (nota+nota2+nota3+nota4) / 4;

                // cod media
                if (media >=7){
                    System.out.println("Aprovado");
                } else if (media >=5 && media <= 7){
                    System.out.println("Recuperação");
                } else {
                    System.out.println("Reprovado");
                }


            } else {
                System.out.println("Fim(rodando)");
                break;
            }
        }

    }
}
