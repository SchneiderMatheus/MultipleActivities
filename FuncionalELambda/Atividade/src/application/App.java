import java.util.Scanner;
import util.SenhaValidacao;

public class App {
    public static void main(String[] args) throws Exception {
       Scanner sc= new Scanner(System.in);

       String senha1 = "java2026";
       String senha2 = "senha@123";
       System.out.println("Senha 1: ");
       System.out.println(tamanhoMin(senha1)+ ", "+ specialChar(senha1));

       System.out.println("Senha 2: ");
       System.out.println(tamanhoMin(senha2)+ ", "+ specialChar(senha2));
       sc.close();
    }
}
