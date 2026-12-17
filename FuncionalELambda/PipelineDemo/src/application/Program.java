package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String path = sc.nextLine();
         try ( BufferedReader bf = new BufferedReader(new FileReader(path))) {
            
         } catch (Exception e) {
            System.out.println("Error: "+e);
         }
    }
}
