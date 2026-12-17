import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class App {
    public static void main(String[] args) throws Exception {
        List<Integer> list =  Arrays.asList(3,4,5,10,7);
        Stream<Integer> stream1 = list.stream();
    }
}
