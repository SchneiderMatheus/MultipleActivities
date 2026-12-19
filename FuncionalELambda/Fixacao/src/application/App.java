package application;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import entities.Employee;

public class App {
    public static void main(String[] args) throws Exception {
        
        try (BufferedReader br = new BufferedReader(new FileReader("/home/mathe/estudos/MultipleActivities/FuncionalELambda/Fixacao/atividade - Página1.csv"))) {
            List<Employee> list = new ArrayList<>();
            String line = br.readLine();
            while (line!=null) {
                String[] fields = line.split(",");
                list.add(new Employee(fields[0], fields[1], Double.parseDouble(fields[2])));
                line = br.readLine();
            }
        } catch (Exception e) {
            System.out.println("Error: "+e);
        }
    }
}
