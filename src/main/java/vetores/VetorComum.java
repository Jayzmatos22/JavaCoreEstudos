package vetores;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class VetorComum {

    public static void main(String[] args) {
        int[] numeros = {1, 4, 1, 3, 2, 10, 32};
        // tamanho
        int[] numeros2 = new int[7];
        numeros2[0] = 12;
        // erro
        numeros2[6] = 1;


        int soma = Arrays.stream(numeros).sum();
        int soma2 = 0;
        double media = soma/numeros.length;

        for (int i = 0; i < numeros.length; i++){
            soma2 = soma2 + numeros[i];
        }

        System.out.println("numeros2: ");
        // 0 em posição não preenchida
        for (int i = 0; i < numeros2.length; i++){
            System.out.println(numeros2[i]);
        }

        for (int n : numeros){
            System.out.println(n);
        }

        System.out.println("soma: "+soma+ " soma2: "+soma2+ " media: "+media);

        System.out.println("=====================================");

        int[] vetorMaior = {3, 54, 71, 54, 129};
        int maior = Arrays.stream(vetorMaior).max().getAsInt();
        System.out.println("maior: "+ maior);

        int maior2 = 0;
        int[] vetorMaior2 = {3, 54, 71, 52, 129};

        for (int i = 0; i < vetorMaior2.length; i++){
            if (vetorMaior2[i] > maior2){
                maior2 = vetorMaior2[i];
            }
        }

        Long qtdPares = Arrays.stream(vetorMaior2)
                        .filter(n -> n % 2 == 0)
                                .count();

        int qtdPares2 = 0;
        for (int n : vetorMaior2){
            if (n % 2 == 0){
                qtdPares2++;
            }
        }

        int[] dobroVetor = Arrays.stream(vetorMaior)
                        .map(n -> n*2).toArray();
        // outra forma
        List<Integer> dobroVetor3 = Arrays.stream(vetorMaior).map(n -> n*3).boxed().toList();


        System.out.println("maior2: "+ maior2);
        boolean prova = maior == maior2;
        System.out.println("prova: "+ prova);
        System.out.println("quantidade pares: "+ qtdPares);
        System.out.println("quantidade pares2: "+ qtdPares2);




    }
}