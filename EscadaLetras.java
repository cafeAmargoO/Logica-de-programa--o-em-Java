package b_ExerciciosLoopFor;

public class EscadaLetras {
    public static void main(String[] args){
        for(int i = 1; i <= 5; i++){
            char letra = 'A';
            for (int coluna = 1; coluna <= i; coluna ++){
                System.out.print(letra);
                letra++;
            }
            System.out.println();
        }
    }
}
