// Anotações no final do código

package a_ExerciciosCondicionais;
public class CarteiraEstudante {
    public static void main(String[] args){
        int idade = 18;
        boolean identidade = true;
        boolean estudante = false;

        if(idade >= 18 && identidade){
            System.out.println("Registro permitida(a)"); // ok
            if (!estudante){
                System.out.println("Registro de carteira negado, você não é estudante(b)"); // ok
            } else {
                System.out.println("Registro de carteira permitido(b)"); // ok
            }
        } else {
            if (idade <= 17 && estudante) {
                System.out.println("Registro permitido(c) - Pessoa menor de idade"); // ok
            } else {
                System.out.println("Registro negado(c)"); // ok
            }
        }
    }
}

/*
   Algoritmo de carteira de estudante - Faz as seguintes verificações;

   (a) - Caso a pessoa seja de maior, verifica se tem identidade, PS[Identidade obrigatória];
         - Caso seja de maior, porém não tiver identidade, o registro será negado, caso tenha;
           - irá verificar se a pessoa é estudante, caso não seja, irá ter o registro negado

   (b) - Caso seja de menor, verifica apenas se é estudante[Identidade não obrigatória];
          - Caso seja estudante, o registro irá ser permitido;
            - caso contrário, irá ser negado caso não seja estudante;
 */