package application;
import java.util.Set;
import java.util.TreeSet;

import entities.Product;

public class DemoTreeSet {
    public static void main(String[] args) {
        Set<Product> set = new TreeSet<>();
        set.add(new Product("TV", 900.0));
        set.add(new Product("Notebook", 1200.0));
        set.add(new Product("Tablet", 400.0));
        
        for (Product p : set) {
            System.out.println(p);
        }
        // quando usando treeset de um objeto, o objeto precisa implementar o comparable, se nao ele nao sabe o que comparar
    }
}
