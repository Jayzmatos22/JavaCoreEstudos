package vetores;

public class Busca {

    public static int buscaBinaria(int[] valores, int procurado) {

        int inicio = 0;

        int fim = valores.length - 1;
        System.out.println("fim: "+fim);
        while (inicio <= fim) {
            // ou int i = inicio; inicio <= fim; inicio++
            int meio = inicio + (fim - inicio) / 2;
            System.out.println("meio: "+meio);
            if (valores[meio] == procurado) {
                return meio;
            } else if (valores[meio] < procurado) {
                inicio = meio + 1;      // descarta a esquerda
            } else {
                fim = meio - 1;         // descarta a direita
            }
        }
        return -1;
    }

    public static void bubbleSort(int[] vetor) {
        for (int i = 0; i < vetor.length - 1; i++) {
            boolean trocou = false;
            for (int j = 0; j < vetor.length - 1 - i; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                    trocou = true;
                }
            }
            if (!trocou) break;            // já ordenado
        }
    }


    public static void insertionSort(int[] vetor) {
        for (int i = 1; i < vetor.length; i++) {   // i = posição da chave (começa no 1!)
            int chave = vetor[i];                  // guarda a chave numa variável
            int j = i - 1;                         // j = vizinho da esquerda
            while (j >= 0 && vetor[j] > chave) {   // enquanto o da esquerda for MAIOR que a chave
                vetor[j + 1] = vetor[j];           // empurra ele uma casa para a direita
                j--;                               // anda para a esquerda
            }
            vetor[j + 1] = chave;                  // coloca a chave no buraco
        }
    }

    public static void main(String[] args){

        int[] exemplo = {10, 20, 30, 40, 50, 60};

        int pos = buscaBinaria(exemplo, 60);
        if (pos != -1) {
            System.out.println("Achou " + exemplo[pos] + " na posição " + pos);
        } else {
            System.out.println("Não encontrado");
        }

    }
}
