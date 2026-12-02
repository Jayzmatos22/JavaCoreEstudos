package vetores;

public class Recursividade {

    public static long fatorial(int numero){
        if(numero <= 1){
            return 1;
        }
        return numero * fatorial(numero-1); // se numero = 2 -> 2*(2-1).
    }

    public static int buscaLinearRecursiva(int[] v, int procurado, int i){
        if (i < 0 || i >= v.length) return -1;
        if (v[i] == procurado) return i;

        return buscaLinearRecursiva(v, procurado, i+1);
    }

    public static void main(String[] args){
        Long resultado = fatorial(10);
        System.out.println(resultado);

        int[] exemplo = {12, 43, 2 ,1};

        int result = buscaLinearRecursiva(exemplo, 2, 0);
        System.out.println(result);

    }


}
