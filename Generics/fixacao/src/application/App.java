package application;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

import entities.Student;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Set<Student> set = new HashSet<>();
        for (char curso = 'A'; curso <= 'C'; curso++) {

            System.out.print("How many students for course " + curso + "?");
            int n1 = sc.nextInt();
            sc.nextLine();
            for (int i = 0; i < n1; i++) {
                Student student = new Student(sc.nextInt());
                set.add(student);
            }
        }
        System.out.println("Numer of students: "+set.size());

        sc.close();
    }
}
