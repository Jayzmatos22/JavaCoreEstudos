package generics;

import java.time.LocalDate;

public class Par<A, B> {
    private final A primeiro;
    private final B segundo;

    public Par(A primeiro, B segundo) {
        this.primeiro = primeiro;
        this.segundo = segundo;
    }

    public A getPrimeiro() { return primeiro; }
    public B getSegundo() { return segundo; }


    public static void main(String[] args) {
        Par<String, LocalDate> emprestimo = new Par<>("Dom Casmurro", LocalDate.now());
        System.out.println("primeiro: "+emprestimo.getPrimeiro() + " segundo: "+emprestimo.getSegundo());
    }
}
