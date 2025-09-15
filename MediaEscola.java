package a_ExerciciosCondicionais;

public class MediaEscola {
    public static void main(String[] args){
        int nota1 = 7;
        int nota2 = 7;
        int nota3 = 7;
        int nota4 = 7;
        int media = (nota1 + nota2 + nota3 + nota4) / 4;

        System.out.println("media:"+media);

        if (media >=7){
            System.out.println("Nota 1: "+nota1);
            System.out.println("Nota 2: "+nota2);
            System.out.println("Nota 3: "+nota3);
            System.out.println("Nota 4: "+nota4);
            System.out.println("Aprovado");
        } else if (media >= 5 && media <= 8) {
            System.out.println("Nota 1: "+nota1);
            System.out.println("Nota 2: "+nota2);
            System.out.println("Nota 3: "+nota3);
            System.out.println("Nota 4: "+nota4);
            System.out.println("Recuperação");
        } else if(media <=5){
            System.out.println("Nota 1: "+nota1);
            System.out.println("Nota 2: "+nota2);
            System.out.println("Nota 3: "+nota3);
            System.out.println("Nota 4: "+nota4);
            System.out.println("Reprovado");
        }
    }
}
