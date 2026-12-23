package util;

import java.util.function.Function;

import entities.Product;

public class Desconto implements Function<Product, Product>{

    @Override
    public Product apply(Product p) {
        double novoPreco = p.getPrice() - p.getPrice() * 0.1;
        return new Product(p.getName(), p.getCategoria(), novoPreco);
    }

}
