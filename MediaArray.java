package b_ExerciciosLoopFor;

public class MediaArray {
    public static void main(String[] args){
    double[] notas = {8.5,7.0, 9.5, 6.0};
    double soma = 0;

    // percorro todo o array
    for (int i = 0; i < notas.length; i++) {
       soma += notas[i];  // somo todos os índices
    }

    //calc media
    double media = soma / 4;
    System.out.println("média: "+media);


 }
}
