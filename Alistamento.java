package a_ExerciciosCondicionais;

public class Alistamento {
    public static void main(String[] args){
        String nome = "Pessoa 1";
        int idade = 17;
        boolean identidade = true;
        boolean ja_alistado = true;

        if (idade >= 18 && identidade){
            System.out.println("Alistamento permitido");
        }
        else if (idade >=18 && ja_alistado) {
            System.out.println("Processo de alistamento completo");
        }
        else {
            System.out.println("Alistamento não autorizado");
        }




    }
}
