package a_ExerciciosCondicionais;

public class SistemaDeLogin {
    public static void main(String[] args) {
        String nome = "adm";
        String senha = "adm123";

        if (nome == nome && senha == senha) {
            System.out.println("Acesso permitido");
        } else {
            System.out.println("Acesso negado");
        }

    }
}
