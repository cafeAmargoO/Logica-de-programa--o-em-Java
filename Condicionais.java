// Operadores lógicos
// 1. && - Se as duas condições forem verdadeiras, execute a condição
// 2. || - Se uma das duas condições forem verdadeira, execute a condição
public class Condicionais {
    public static void main(String[] args){
        int idade = 17;
        boolean identidade = false;
        boolean estudante = false;

        // utilizando &&

        // se idade = 17 e var bool [identidade] = true - retorno: False (correto)
        // se idade = 18 e var bool [identidade] = false - retorno: True(correto)
        // se idade = 18 e var bool [identidade] = true - retorno: True(correto)

        if (idade >= 18 && identidade) {
            System.out.println("Pode se registrar(a)");
        } else {
            System.out.println("Não é possível prosseguir com o registro(a)");
        }
        // utilizando ||
        // se idade = 18 e var bool [estudante] = true - retorno: True(correto)
        // se idade = 17 e var bool [estudante] = true - retorno:True(correto)
        // se idade = 18 e var bool [estudante] = false - retorno: True(correto)
        // se idade = 17 e var bool [estudante] = false - retorno: False(correto)
        if (idade >= 18 || estudante){
            System.out.println("Registro liberado(b)");
        } else { System.out.println("Registro negado(b)"); }

        // utlizando !
        // [!] inverte a condição, a primeira é False e a segunda True

        if (!estudante){
            System.out.println("Deverá pagar inteira(c)");
        } else { System.out.println("Deverá pagar meia{c}");}
    }
}
