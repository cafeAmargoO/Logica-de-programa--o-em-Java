package b_ExerciciosLoopFor;
/* Lógica Algorithm
  .1 - String[] dias = {"Segunda"...} crio matriz, array
  .2 - Loop for, utilizo a variável[i] para percorrer todo o vetor
                                                       */

public class DiasDaSemana{
    public static void main(String[] args){
        String[] dias = {"Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sabado", "Domingo"};

        for (int i = 0; i < dias.length; i ++){
            System.out.print(dias[i]);
        }
    }
}
