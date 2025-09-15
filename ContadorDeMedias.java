package c_ExerciciosLoopWhile;

public class ContadorDeMedias {
    public static void main(String[] args){
        double[] media = {6.5, 8.0, 9.5, 9.0, 5.5};
        double maior = media[0];
        double menor = media[0];
        int ctd = 0;

        for(int i = 0; i < media.length; i++){
            if (media[i] >= 7) {
                ctd++;
            }
            if (media[i] > maior){
                maior = media[i];
            }
            if(media[i] < menor){
                 menor = media[i];
            }
        }
        System.out.println("qtde maior média: "+maior);
        System.out.println("qtde de menores médias: "+menor);
        System.out.println("qtde de notas acima de 7.0: "+ctd);
    }
}

/* 1 - Declarações de arrays e variáveis;
   2 - percorro array utilizando loop;

   * condições *

   1 - verifico se algum dos índices são maiores que 7, e marco a qtd de indices;
   2 - pego primeiro índice maior que 0, e vou guardando, logo, vou pegar os menores e vou guardando;
*/
