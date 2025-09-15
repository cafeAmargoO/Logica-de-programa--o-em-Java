package b_ExerciciosLoopFor;

/*
  Lógica do Algorithm

  loop 1 - Percorre o loop de 1 até 5,
            run>> 1
                  2...
   loop 2 - for(começo em 1, e percorro até a quantidade total de índices do primeiro loop,incremento){...}.
            Percorro a quantidade total de índices do primeiro loop.
  */

public class PadraNumerico {
    public static void main(String[] args){
        for (int linha=1; linha <=5; linha++){
            for (int numero =1; numero <= linha; numero++){
                System.out.print(linha);
            }
            System.out.println();
        }
    }
}
