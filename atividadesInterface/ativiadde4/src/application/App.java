package application;

import java.util.ArrayList;
import java.util.List;

import entities.Produto;

public class App {
    public static void main(String[] args) throws Exception {
        List <Produto> list = new ArrayList<>();
        list.add(new Produto("TV", 100.0));
    }
}
