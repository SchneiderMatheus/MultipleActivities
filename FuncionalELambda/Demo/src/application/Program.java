package application;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import entities.MYComparator;
import entities.Product;

public class Program {
    public static void main(String[] args) {
        List<Product> list = new ArrayList<>();
        list.add(new Product("TV", 900.0));
        list.add(new Product("Notebook", 1200.0));
        list.add(new Product("Tablet", 400.0));

        //Comparator<Product> comp = (p1, p2) -> p1.getName().toUpperCase().compareTo(p2.getName().toUpperCase()); /* funcao anonima.*/
        

        /*
            Comparator<Product> comp = new Comparator<Product>() { // classe anonima

            @Override
            public int compare(Product p1, Product p2) {
                return p1.getName().toUpperCase().compareTo(p2.getName().toUpperCase());
                
            }

        };
        */
        list.sort((p1, p2) -> p1.getName().toUpperCase().compareTo(p2.getName().toUpperCase())); //funcao lambda
        // list.sort(new MYComparator()); usando classe my comparator

        for (Product product : list) {
            System.out.println(product);
        }
    }
}
