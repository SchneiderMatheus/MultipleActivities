package application;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import entities.Employee;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc= new Scanner (System.in);
        try (BufferedReader br = new BufferedReader(new FileReader("/home/mathe/estudos/MultipleActivities/FuncionalELambda/Fixacao/atividade - Página1.csv"))) {
            List<Employee> list = new ArrayList<>();
            System.out.println("Enter salary: ");
            double salary = sc.nextDouble();
            String line = br.readLine();
            while (line!=null) {
                String[] fields = line.split(",");
                list.add(new Employee(fields[0], fields[1], Double.parseDouble(fields[2])));
                line = br.readLine();
            }
            List<String> emails =  list.stream().filter(x -> x.getSalary() > salary).map(x-> x.getEmail()).collect(Collectors.toList());
            double soma = list.stream().filter(x-> x.getName().charAt(0)=='M').mapToDouble(x -> x.getSalary()).sum();

            /*Teacher's version:
            double sum = list.stream()
					.filter(x -> x.getName().charAt(0) == 'M')
					.map(x -> x.getSalary())
					.reduce(0.0, (x, y) -> x + y);
             */
            System.out.println("Emails of people whose salary is more than "+salary+":");
            System.out.println(emails);
            System.out.println("Sum of salary of people whose name starts with 'M': " +soma);
        } catch (Exception e) {
            System.out.println("Error: "+e);
        }
        sc.close();
    }
}
