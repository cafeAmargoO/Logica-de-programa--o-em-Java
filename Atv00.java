package c_ExerciciosLoopWhile;

public class Atv00 {
    public static void main(String[] args){
        int num = 50;
        int ctd = 0;
        for(int i = 0; i <= num; i++){
            ctd += i;
        }
        System.out.println("Soma total: "+ctd);
    }
}
