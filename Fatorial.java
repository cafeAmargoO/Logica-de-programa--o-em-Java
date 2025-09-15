package b_ExerciciosLoopFor;

public class Fatorial {
    public static void main(String[] args){
        int n = 10;
        int fac = 1;
        for (int i = 1; i <= n; i++){
            fac *= i;
        }
        System.out.println("fac: "+fac);
    }
}
