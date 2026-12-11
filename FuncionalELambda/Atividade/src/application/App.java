package application;
import java.util.Scanner;
import util.SenhaValidacao;

public class App {
    public static void main(String[] args) throws Exception {
       Scanner sc= new Scanner(System.in);

        SenhaValidacao tamanhoMin = senha -> senha.length() >= 8;
        SenhaValidacao specialChar = senha -> senha.contains("@") || senha.contains("#");

       String senha1 = "java2026";
       String senha2 = "senha@123";

       System.out.println("Senha 1: ");
       System.out.println(" Tamanhao valido? "+ tamanhoMin.validar(senha1) + ", Senha forte? " + specialChar.validar(senha1));

       System.out.println("Senha 2: ");
       System.out.println(" Tamanhao valido? "+ tamanhoMin.validar(senha2) + ", Senha forte? " + specialChar.validar(senha2));
       sc.close();
    }
}
