package b_ExerciciosLoopFor;

public class ContadorPares {
    public static void main(String[] args){
        int inicio = 10;
        int fim = 20;
        int ctd = 0;
        for (int i = inicio; i <= fim; i++) {
            if (i % 2 == 0){
                ctd++;
            }
        }
        System.out.println("Entre "+inicio+" e "+fim+" há " +ctd+ " números pare");
    }

}
