package vetores;

public class Algoritmos {

    public static long somaSequencial(int n ) {
        long soma = 0;
        for (int i = 1; i <= n; i++) {
            soma += i;
        }
        return soma;
    }

    public static long somaGauss(int n) {        // O(1): uma conta
        return (long) n * (n + 1) / 2;
    }

    public static boolean temRepetido(int[] v) {
        int comparacoes = 0;
        for (int i = 0; i < v.length; i++) {
            System.out.println("Laço j: " + i);
            for (int j = 0; j < v.length; j++) {     // laço de dentro: n voltas para CADA i
                System.out.println("Laço j: " + j);
                comparacoes++;
                if (i != j && v[i] == v[j]) {
                    System.out.println("Comparações: " + comparacoes);
                    return true;
                }
            }
        }
        System.out.println("Comparações: " + comparacoes);
        return false;
    }

    public static void main(String[] args) {
        long ini = System.nanoTime();
        somaSequencial(1000000);
        long fim = System.nanoTime();
        System.out.println("Tempo (ns): " + (fim - ini));


        int[] exemplo = {1, 2, 4, 3, 6};
        boolean resultado = temRepetido(exemplo);
        System.out.println("resultado: " + resultado);


    }
}
