package generics;

import interfacesEAbstracoes.example1.Livro;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Estante<T> {

    private final List<T> itens = new ArrayList<>();

    public void adicionar(T item) { itens.add(item); }

    public Optional<T> pegar(int i) {
        if (i < 0 || i > itens.size()) {
            throw new  IndexOutOfBoundsException("Estante vazia nesse indicie "+i);
        }
        return Optional.ofNullable(itens.get(i));
    }

    public int quantidade(){ return itens.size(); }

    public List<T> listarTodos(){
        return itens;
    }

    public static void main(String[] args){
        Estante estante = new Estante();
        estante.adicionar(new Livro("Dom Casmurro"));
        estante.adicionar("um texto qualquer");


        Estante<Livro> livros = new Estante<>();
        livros.adicionar(new Livro("Juanito"));

        Optional item = livros.pegar(4);
        System.out.println("item: "+item);

        /*livros.adicionar("um texto"); */            // NÃO COMPILA: String não é Livro
        livros.pegar(0); // sem cast
        System.out.println("todos: "+estante.listarTodos());
    }
}
