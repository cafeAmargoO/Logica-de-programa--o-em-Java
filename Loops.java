public class Loops {
    public static void main(String[] args) {

        int total = 0;

        // for (inicialização; condição; atualização;)

        for (int i = 1; i <= 5; i++){
            System.out.println("número: "+ i);
        }
        // o incremento [--] é utilizado para contagens regressivas

        for (int num = 5; num >= 1; num --) {
            System.out.println("Contagem regressiva: "+ num);
        }

        for (int num1 = 1; num1 <= 4; num1 ++) {
            total = total + num1;
            System.out.println("número "+ num1 +" total "+ total);
        }
    }
}
