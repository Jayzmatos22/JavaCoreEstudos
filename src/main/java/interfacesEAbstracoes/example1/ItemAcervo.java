package interfacesEAbstracoes.example1;

import java.time.LocalDate;
import java.util.List;

public abstract class ItemAcervo {

    private final String titulo;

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

        LocalDate hoje = LocalDate.now();
        System.out.println("acervo: ");
        List<ItemAcervo> acervos = List.of(dvd, revista, livro);

        for (ItemAcervo acervo : acervos){
            LocalDate data = acervo.calcularVencimento(hoje);
            System.out.println("objeto: "+acervo.titulo+", data: "+data);
        }
    }
}
