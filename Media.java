package b_ExerciciosLoopFor;

import java.util.Scanner;

public class Media {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float soma = 0;

        System.out.println("Nome: ");
        String nome = scanner.nextLine();

        for (float i = 1; i <= 4; i++) {
            System.out.println("Nota: ");
            float nota = scanner.nextFloat();
            soma += nota;
        }
        float media = soma / 4;
        System.out.println(media);
        if (media>=7){
            System.out.println("Aluno: "+nome);
            System.out.println("Média: "+media);
            System.out.println("SITUAÇÃO: Aprovado");
        } else if (media>= 5 && media <=7){
            System.out.println("Aluno: "+nome);
            System.out.println("Média: "+media);
            System.out.println("SITUAÇÃO: Recuperação");
        } else {

            System.out.println("Aluno: "+nome);
            System.out.println("Média: "+media);
            System.out.println("SITUAÇÃO: Reprovado");
        }
        scanner.close();
    }
}
