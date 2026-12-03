import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

public class App {
    public static void main(String[] args) throws Exception {
        String path = "/home/mathe/estudos/MultipleActivities/Generics/fixacaoMap/in.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            Map<String,Integer> votos = new TreeMap<>();
            String line = br.readLine();
            while (line != null) {
                String [] fields = line.split(",");
                String name = fields[0];
                int numero= Integer.parseInt(fields[1]);

                if (votos.containsKey(name)) {
                    int voteSoFar = votos.get(name);
                    votos.put(name, voteSoFar+numero);
                } else {
                    votos.put(name, numero);
                }
                line = br.readLine();
                
            }

            for (String key : votos.keySet()) {
                System.out.println(key+": "+votos.get(key));
            }

            System.out.println("Done");

            
        } catch (IOException e) {
            System.out.println("Error: "+e.getMessage());
        }
    }
}
