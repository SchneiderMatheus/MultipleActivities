package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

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
            System.out.println(list);
         } catch (Exception e) {
            System.out.println("Error: "+e);
         }
         sc.close();
    }
}
