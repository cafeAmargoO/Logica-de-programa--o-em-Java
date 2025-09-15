package b_ExerciciosLoopFor;

public class SomaAteN {
    public static void main(String[] args){
        int n = 10;
        int soma = 0;
        // for(começe em i, vá até n, e some)
        for(int i = 1; i <= n; i++) {
            soma += i;
        }
        System.out.println("A soma dos primeiros "+n+ " números é "+soma);
    }

}
