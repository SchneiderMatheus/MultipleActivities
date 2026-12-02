import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws Exception {
        String path = "/home/mathe/estudos/MultipleActivities/Generics/in.txt.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line = br.readLine();

            
        } catch (IOException e) {
            System.out.println("Error: "+e.getMessage());
        }
    }
}
