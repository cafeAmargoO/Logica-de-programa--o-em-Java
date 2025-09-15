package b_ExerciciosLoopFor;

public class PorcentagemFor {
    public static void main(String[] args){
        int base = 2;
        int expoente = 5;
        int resultado = 1;

        for (int i = 0; i < expoente; i++){
            resultado *= base;
        }

        System.out.println(base+" elevado a "+expoente+" é "+resultado);
    }
}

/* Começo em [i] e multiplico de 1 em 1 c base [expoente] vezes; */


