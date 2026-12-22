package application;

import java.util.List;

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
        
        
    }
}
