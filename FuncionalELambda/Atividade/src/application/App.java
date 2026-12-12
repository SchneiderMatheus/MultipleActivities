package application;
import java.util.function.Predicate;

public class App {
    public static void main(String[] args) throws Exception {
        Predicate<String> tamanhoMin = senha -> senha.length() >= 8;
        Predicate<String> specialChar = senha -> senha.contains("@") || senha.contains("#");

        String senha1 = "java2026";
        String senha2 = "senha@123";

        System.out.println("Senha 1: ");
        System.out.println("Tamanho valido? " + tamanhoMin.test(senha1) + ", Senha forte? " + specialChar.test(senha1));

        System.out.println("Senha 2: ");
        System.out.println("Tamanho valido? " + tamanhoMin.test(senha2) + ", Senha forte? " + specialChar.test(senha2));
    }
}
