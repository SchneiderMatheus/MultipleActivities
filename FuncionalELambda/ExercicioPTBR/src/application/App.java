package application;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import entities.Product;

public class App {
    public static void main(String[] args) throws Exception {
        List<Product> produtos = List.of(
                new Product("Notebook", "Eletrônicos", 3500.00),
                new Product("Mouse", "Eletrônicos", 120.00),
                new Product("Clean Code", "Livros", 95.00),
                new Product("Café Especial", "Alimentos", 45.00),
                new Product("Monitor", "Eletrônicos", 1200.00),
                new Product("O Senhor dos Anéis", "Livros", 150.00));
        
        List<String> eletronicosMais500= produtos.stream().filter(x -> x.getCategoria().equals("Eletrônicos")).filter(x-> x.getPrice()>500.0).map(x-> x.getName()).collect(Collectors.toList());
        System.out.println(eletronicosMais500);
        System.out.println("-------------------------------------------------------------------------------------------------------");

        Double livrosSum = produtos.stream().filter(x -> x.getCategoria().equals("Livros")).mapToDouble(x-> x.getPrice()).sum();
        System.out.println("Soma do preço dos livros: R$ "+livrosSum);
        System.out.println("-------------------------------------------------------------------------------------------------------");
        
        Map<String, List<Product>> categorias = produtos.stream().collect(Collectors.groupingBy(x-> x.getCategoria()));
        System.out.println(categorias);
        System.out.println("-------------------------------------------------------------------------------------------------------");

        String maisCaro = produtos.stream().max(Comparator.comparing(x-> x.getPrice())).map(x-> x.getName()).orElse("Nenhum Produto");
        System.out.println("o Produto mais caro é: "+maisCaro);
        System.out.println("-------------------------------------------------------------------------------------------------------");

        List<Product> desconto = produtos.stream().map(p-> new Product(p.getName(), p.getCategoria(), p.getPrice()*0.9)).toList();
        System.out.println(desconto);
    }
}
