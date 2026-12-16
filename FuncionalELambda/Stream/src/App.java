import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class App {
    public static void main(String[] args) throws Exception {
        List <Integer> list = Arrays.asList(3,4,5,19,1);

        Stream <Integer> stream1 = list.stream().map(x-> x*10);
        System.out.println(Arrays.toString(stream1.toArray()));// forma do professor
        list.stream().forEach(System.out::println);

        Stream<String> stream2 = Stream.of("Maria", "Alex", "Bob");
        System.out.println(Arrays.toString(stream2.toArray()));

        Stream<Integer> stream3 = Stream.iterate(0, x -> x+2);
        System.out.println(Arrays.toString(stream3.limit(20).toArray()));

        Stream<Long> stream4 = Stream.iterate(new Long[] {0L, 1L}, p -> new Long[]{p[1], p[0]+p[1]}).map(p ->p[0]);
        System.out.println(Arrays.toString(stream4.limit(20).toArray()));
    }
}
