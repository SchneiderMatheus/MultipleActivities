package applications;
import java.util.Map;
import java.util.TreeMap;

public class App {
    public static void main(String[] args) throws Exception {
        Map<String, String> cookies = new TreeMap<>();

        cookies.put("username", "Maria");
        cookies.put("email", "malu@gmail.com");
        cookies.put("phone", "92695550");

        cookies.remove("email");
        cookies.put("phone", "99771133");

        System.out.println("Contains 'phone' key: " + cookies.containsKey("phone"));
        System.out.println("phone number: " + cookies.get("phone"));
        System.out.println("Email: " + cookies.get("email"));
        System.out.println("Size: " + cookies.size());

        
        System.out.println();
        System.out.println("All Cookies:");
        for (String key : cookies.keySet()) {
            System.out.println(key + ": "+cookies.get(key));
        }
    }
}
