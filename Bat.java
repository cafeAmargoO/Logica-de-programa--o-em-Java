package c_ExerciciosLoopWhile;
import java.util.Scanner;
public class Bat {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        int hpUser = 100;
        int hpNpc = 100;

        while(hpUser > 0 && hpNpc > 0){
            System.out.println("HpUser:"+hpUser);
            System.out.println(" ");
            System.out.println("HpEnemy: "+hpNpc);
            System.out.println(" Press 1 for atk: ");
            int atk = teclado.nextInt();
            if (atk == 1){
                hpNpc -=  5;
                System.out.println("Npc atacado");
            }

            if (hpNpc> 0){
                hpUser -= 3;
                System.out.println("O NPC contra-atacou!");
            }

            if (hpUser <= 0 && hpNpc <=0){
                System.out.println("Empate");
            } else if (hpUser <= 0){
                System.out.println("Vc perdeu");
            } else {
                System.out.println("Vc ganhou");
            }
        }
    }
}
