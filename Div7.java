package b_ExerciciosLoopFor;
// reparar código;
public class Div7{
    public static void main(String[] args){
        int inicio = 100;
        int fim = 200;
        int ctd = 0;
        int maior = 0;
        int menor = 0;
        boolean first = true;

        for (int i = inicio; i <= fim; i++){
            if (i % 7 == 0){  // se ele achar um número dívisivel por 7, executará -
                ctd++;

                if (first){ // esté bloco;
                    maior = i;
                    menor = i;
                    first = false;
                }
                if(i > maior){
                    maior = i;
                }
                if(i < menor){
                    menor = i;
                }
            }

        }
        System.out.println("maior num divisivel por 7: "+maior);
        System.out.print("menor num divisivel por 7: "+menor);
        System.out.println(" ");
        System.out.println("qtde números que dividem por 7: "+ctd);
    }
}
