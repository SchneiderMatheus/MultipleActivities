package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import entities.Product;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String path = sc.nextLine();
         try ( BufferedReader bf = new BufferedReader(new FileReader(path))) {
            List<Product> list = new ArrayList<>();
            String line = bf.readLine();

            while (line != null) {
                String[] fields = line.split(",");
                list.add(new Product(fields[0], Double.parseDouble(fields[1])));
                line = bf.readLine();
            }

            double avg = list.stream().map(p-> p.getPrice()).reduce(0.0, (x,y) -> x + y) /list.size();
            System.out.println("Average price: "+avg);

            Comparator<String> comp = (s1,s2) -> s1.toUpperCase().compareTo(s2.toUpperCase());
            List<String> names = list.stream().filter(p -> p.getPrice()<avg).map(p -> p.getName()).sorted(comp.reversed()).collect(Collectors.toList());

            System.out.println(names);
         } catch (Exception e) {
            System.out.println("Error: "+e);
         }
         sc.close();
    }
}
