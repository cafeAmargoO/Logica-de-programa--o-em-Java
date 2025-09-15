package a_ExerciciosCondicionais;

public class CadRegist {
    public static void main(String[] args){
        int idade = 18;
        boolean identidade = false;
        boolean comprovante_de_residencia = true;
        boolean cpf = true;

        if (idade >= 18 && identidade && cpf && comprovante_de_residencia && cpf){
            System.out.println(" Registro permitido ");
        } else {
            System.out.println(" Registro negado ");
        }
    }
}
