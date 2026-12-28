package interfaces;

import java.time.LocalDate;

public abstract class ItemAcervo {

    protected String titulo;

    public ItemAcervo(String titulo){
        this.titulo = titulo;
    }

    public abstract long prazoEmDias();

    public LocalDate calcularVencimento(LocalDate retirada) {
        return retirada.plusDays(prazoEmDias());

    }

    public static void main(String[] args) {
        ItemAcervo dvd = new Dvd("Cronicas de Narnia");
        LocalDate retiradaDvd = LocalDate.of(2026, 12, 28);
        LocalDate vencimentoDvd = dvd.calcularVencimento(retiradaDvd);
        System.out.println("dvd: "+vencimentoDvd);

        ItemAcervo revista = new Revista("Jornal 2026");
        LocalDate retiradaRevista  = LocalDate.of(2026, 11, 10);
        LocalDate vencimentoRevista = revista.calcularVencimento(retiradaRevista);
        System.out.println("revista: "+vencimentoRevista);

        ItemAcervo livro = new Livro("Harry potter");
        LocalDate retiradaLivro = LocalDate.of(2026, 9, 5);
        LocalDate vencimentoLivro = livro.calcularVencimento(retiradaLivro);
        System.out.println("livro: "+vencimentoLivro);
    }
}
