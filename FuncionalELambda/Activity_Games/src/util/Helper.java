package util;

import java.util.List;
import java.util.function.Predicate;
import entities.Game;

public class Helper {
    public static void printFilteredGames(List<Game> list, Predicate<Game> criteria){
        list.stream().filter(criteria).forEach(System.out::println);
    }
}
