package b_ExerciciosLoopFor;
import java.util.Scanner;
public class TabuadaIterativa {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);

        System.out.println("tabuada: (Digite um número)");
        int num = teclado.nextInt();

        for(int i = 1; i <=10; i++){
            System.out.println(i +" X " +num +" = "+(i*num));
        }
    }
}
