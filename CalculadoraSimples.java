package a_ExerciciosCondicionais;
public class CalculadoraSimples {
    public static void main(String[] args){
        double num1 = 25;
        double num2 = 2;
        char operador = '-';
        double resultado;

        if (operador == '+') {
            resultado = num1 + num2;
            System.out.println("Soma: "+resultado);
        } else if (operador == '-') {
            resultado = num1 - num2;
            System.out.println("Subtração: "+resultado);
        } else if (operador == '*') {
            resultado = num1 * num2;
            System.out.println("Multiplicação: "+resultado);
        } else if (operador == '/'){
            if (num2 !=0) {
                resultado = num1/num2;
                System.out.println("Divisão: "+ resultado);

            } else {
                System.out.println("Erro, divisão por zero");
            }
        } else {
            System.out.println("Operação ínvalida");

        }    }
}
