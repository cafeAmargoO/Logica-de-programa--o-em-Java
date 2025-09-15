package a_ExerciciosCondicionais;

public class FilaCinema {
    public static void main(String[] args) {
        boolean acompanhado = true;
        boolean carteira_de_estudante = true;
        int idade = 17;

        if (idade >=18) {
            if (carteira_de_estudante){
                System.out.println("Acesso permitio, pagará meia");
            } else {
                System.out.println("Acesso permitido, pagará inteira");
            }

        } else {
            if(acompanhado){
                System.out.println("Acesso permitido com acompanhante");
            } else {
                System.out.println("Quem é de menor não pode entrar sozinho");
            }
        }
    }
}
