package map;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Série completa de HashMap: métodos de conveniência, merge e stream sobre entrySet.
 */
public class HashMapExercicios {

    public static void main(String[] args) {
        Map<String, Integer> estoque = new HashMap<>();
        estoque.put("mouse", 15);      estoque.put("teclado", 25);
        estoque.put("monitor", 0);     estoque.put("headset", 0);
        estoque.put("notebook", 7);    estoque.put("pc", 2);
        estoque.put("cadeira", 4);     estoque.put("webcam", 5);
        estoque.put("ssd", 25);        estoque.put("hd", 12);
        estoque.put("memoria", 30);    estoque.put("placa-video", 3);
        estoque.put("fonte", 8);       estoque.put("gabinete", 8);
        estoque.put("cooler", 40);     estoque.put("mousepad", 60);
        estoque.put("cabo-hdmi", 60);  estoque.put("microfone", 5);
        estoque.put("impressora", 1);  estoque.put("Monitor", 9);

        Map<String, Double> preco = new HashMap<>();
        preco.put("mouse", 89.90);       preco.put("teclado", 249.00);
        preco.put("monitor", 899.00);    preco.put("headset", 320.50);
        preco.put("notebook", 4200.00);  preco.put("pc", 3150.00);
        preco.put("cadeira", 1250.00);   preco.put("webcam", 180.00);
        preco.put("ssd", 349.90);        preco.put("hd", 289.00);
        preco.put("memoria", 210.00);    preco.put("placa-video", 2890.00);
        preco.put("fonte", 410.00);      preco.put("gabinete", 380.00);
        preco.put("cooler", 95.00);      preco.put("mousepad", 45.00);
        preco.put("cabo-hdmi", 35.00);   preco.put("microfone", 540.00);
        preco.put("impressora", 780.00); preco.put("Monitor", 899.00);

        Map<String, String> categoria = new HashMap<>();
        categoria.put("mouse", "periferico");     categoria.put("teclado", "periferico");
        categoria.put("headset", "periferico");   categoria.put("webcam", "periferico");
        categoria.put("mousepad", "periferico");  categoria.put("microfone", "periferico");
        categoria.put("ssd", "componente");       categoria.put("hd", "componente");
        categoria.put("memoria", "componente");   categoria.put("placa-video", "componente");
        categoria.put("fonte", "componente");     categoria.put("gabinete", "componente");
        categoria.put("cooler", "componente");    categoria.put("notebook", "maquina");
        categoria.put("pc", "maquina");           categoria.put("impressora", "maquina");
        categoria.put("monitor", "tela");         categoria.put("Monitor", "tela");
        categoria.put("cabo-hdmi", "cabo");       categoria.put("cadeira", "movel");

        System.out.println("get(webcam): " + estoque.get("webcam"));                        // null
        System.out.println("getOrDefault(webcam): " + estoque.getOrDefault("webcam", 0));   // 0
        System.out.println("get notebook: "+estoque.get("Notebook"));
        System.out.println("get notebook: "+estoque.get("notebook"));

        estoque.putIfAbsent("monitor", 10);        // já existe (com 0), não grava
        estoque.putIfAbsent("cadeira", 4);         // ausente, grava

        System.out.println("Após putIfAbsent: " + estoque);

        estoque.values().removeIf(v -> v == 0);    // view: altera o mapa
        //int n = 15;
        //estoque.values().removeIf(v -> Math.pow(v, 2) >= n);
        // remove todos que elevado v a 2 é >= n



        System.out.println("Sem zerados: " + estoque);

        estoque.replaceAll((k, v) -> v * 2);
        System.out.println("Dobrado: " + estoque);

        estoque.merge("mouse", 5, Integer::sum);   // existe: soma
        estoque.merge("webcam", 5, Integer::sum);  // ausente: grava 5

        estoque.forEach((nome, qtd) -> System.out.println(nome + ": " + qtd));

        List<String> mais20 = estoque.entrySet().stream()
                .filter(e -> e.getValue() > 20)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println("Mais de 20: " + mais20);

        Map<Integer, String> reverso = estoque.entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getValue, Map.Entry::getKey, (jaEstava, chegou) -> jaEstava));
        System.out.println("Reverso: " + reverso);

        // explode se dois produtos tiverem a mesma quantidade (Duplicate key)
        estoque.put("pendrive", estoque.get("webcam"));
        try {
            estoque.entrySet().stream()
                    .collect(Collectors.toMap(Map.Entry::getValue, Map.Entry::getKey));
        } catch (IllegalStateException e) {
            System.out.println("Com quantidade repetida: " + e.getMessage());
        }

        System.out.println(estoque.get("ssd"));
        System.out.println(estoque.getOrDefault("ssd-nvme", 0));

        // +10 mouse e 10 pendrive
        estoque.merge("mouse", 10, Integer::sum);
        estoque.merge("pendrive", 10, Integer::sum);

        System.out.println("após merge: "+estoque);

        //
        List<String> un20 = estoque.entrySet().stream()
                .filter(p -> p.getValue() > 20)
                .map(Map.Entry::getKey)
                .sorted(Comparator.naturalOrder())
                .toList();

        System.out.println("+20u ordem: "+un20);

        String maior = estoque.entrySet().stream()
                .max(Comparator.comparing(Map.Entry::getValue))
                .map(Map.Entry::getKey)
                .orElseThrow();

        System.out.println("maior nome: "+maior);

        // máximo entre o atual e novo - Math::max
        estoque.merge("mouse", 46, Integer::max);

        Map<String, List<String>> grupoNomes = categoria.entrySet().stream()
                        .collect(Collectors.groupingBy(Map.Entry::getValue, Collectors.mapping(
                                Map.Entry::getKey, Collectors.toList()
                        )));

        Map<String, Long> qtdCat = categoria.entrySet().stream()
                        .collect(Collectors.groupingBy(Map.Entry::getValue, Collectors.counting()));

        Map<Boolean, List<String>> filtro500 = preco.entrySet().stream()
                        .collect(Collectors.partitioningBy(p -> p.getValue() > 500,
                                Collectors.mapping(Map.Entry::getKey, Collectors.toList())));

        System.out.println("atualizado: "+estoque);
        System.out.println("grupoNomes: "+grupoNomes);
        System.out.println("quantidade por categoria: "+qtdCat);
        System.out.println("filtro 500 por categoria: "+filtro500);


    }
}
