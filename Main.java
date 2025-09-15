package POOIterativo1;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        Bolo meuBolo = new Bolo();

        // sabor
        System.out.println("Qual sabor deseja?: ");
        String nome = teclado.nextLine();
        meuBolo.sabor = nome;

        // tamanho
        System.out.println("Qual tamanho deseja?: ");
        int tamanho = teclado.nextInt();
        meuBolo.tamanho = tamanho;

        // Cobertura
        System.out.println("(1) - add cobertura/ (2) - sem cobertura: ");
        int c = teclado.nextInt();
        if (c == 1){
            meuBolo.temSabor = true;
            System.out.println("tem cobertura");
        } else {
            System.out.println("não tem cobertura");
        }

        System.out.println("Bolo sabor: "+meuBolo.sabor+"| Tamanho: "+meuBolo.tamanho+"| Com cobertura: "+meuBolo.temSabor);

        meuBolo.Assar();

    }
}
