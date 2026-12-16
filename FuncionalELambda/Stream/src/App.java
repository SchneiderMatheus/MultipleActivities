import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class App {
    public static void main(String[] args) throws Exception {
        List <Integer> list = Arrays.asList(3,4,5,19,1);

        Stream <Integer> stream1 = list.stream();
        System.out.println(Arrays.toString(stream1.toArray()));// forma do professor
        list.stream().forEach(System.out::print);
    }
}
