public class MaiorEntreTres {
    public static void main(String[] args) {
        int num1 = 50;
        int num2 = 50;
        int num3 = 50;


        if (num1 > num2 && num1 > num3){
            int maior = num1;
            System.out.println("maior: "+maior);
        } else if (num2 > num1 && num2 > num3){
            int maior = num2;
            System.out.println("maior: "+maior);
        } else if (num3 > num1 && num3 > num2){
            int maior = num3;
            System.out.println("maior: "+maior);
        } else {
            System.out.println("valores iguais");
        }
    }

}
