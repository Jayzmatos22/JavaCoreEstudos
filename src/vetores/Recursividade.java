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

    public static int somaVetor(int[] v, int i){
        if (i < 0 || i > v.length-1) return 0;
        return  v[i] + somaVetor(v, i+1);
    }

    public static int potencia(int base, int exp){
        if (base != 0 && exp == 0) return 1;
        if (base == 0 && exp > 0) return 0;

        if (base == 0 && exp == 0) return -1;

        // exemplo -  2⁴ = 2 × 2 × 2 × 2
        return base * potencia(base, exp-1);

    }

    public static void main(String[] args){
        Long resultado = fatorial(10);
        System.out.println(resultado);

        int[] exemplo = {12, 43, 2 ,1};
        int[] exemplo2 = {10, 20, 30};

        int result = buscaLinearRecursiva(exemplo, 2, 0);
        System.out.println(result);

        int resultadoSoma = somaVetor(exemplo2, 0);
        System.out.println("resultado vetor: " +resultadoSoma);

        int pt = potencia(20, 4);
        System.out.println("resultado potencia: " +pt);

    }




}
