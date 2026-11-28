import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class Demo2 {
    public static void main(String[] args) {
        Set<Integer> a = new TreeSet<>(Arrays.asList(0, 2, 4, 5, 6, 8, 10));
        Set<Integer> b = new TreeSet<>(Arrays.asList(5, 6, 7, 8, 9, 10));
        // union
        Set<Integer> c = new TreeSet<>(a); // Posso instancir o conjunto C com tudo que tem no conjunto a
        c.addAll(b); // fazendo a união do C com o B.
        System.out.println(c);
        // intersection
        Set<Integer> d = new TreeSet<>(a); // novamente conjunto d como copia do conjunto a
        d.retainAll(b); //retendo somente aqueles elementos que tem em ambos conjuntos
        System.out.println(d);
        // difference
        Set<Integer> e = new TreeSet<>(a);
        e.removeAll(b); // remover do conjunto E tudo aquilo que tem no conjunto A
        System.out.println(e);
    }
}
