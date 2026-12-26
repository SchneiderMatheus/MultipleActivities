package application;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import entities.Game;
import util.Discount;
import util.Helper;

public class App {
    public static void main(String[] args) throws Exception {
        List<Game> games = Arrays.asList(
                new Game("Elden Ring", "RPG", 249.90, 9.8),
                new Game("Hollow Knight", "Indie", 46.99, 9.5),
                new Game("Cyberpunk 2077", "RPG", 199.90, 8.7),
                new Game("Hades", "Indie", 73.99, 9.6),
                new Game("God of War", "Action", 199.90, 9.7),
                new Game("Starfield", "RPG", 299.00, 7.5),
                new Game("Celeste", "Indie", 36.99, 9.4));

        List<String> indieGames = games.stream().filter(x -> x.getGenre().equals("Indie"))
                .filter(x -> x.getRating() >= 9.5).map(x -> x.getTitle()).toList();
        System.out.println("Indie games with rating equal or higher than 9.5: ");
        indieGames.forEach(System.out::println);
        System.out.println("---------------------------------------------------------------------------------------");
        List<Game> rpgGames = games.stream().filter(x -> x.getGenre().equals("RPG")).map(new Discount()).toList();
        rpgGames.forEach(System.out::println);

        Function<Game, Game> applyDiscount = g -> new Game(g.getTitle(), g.getGenre(), g.getPrice() * 0.8,
                g.getRating());

        List<Game> rpgGames2 = games.stream()
                .filter(x -> x.getGenre().equals("RPG"))
                .map(applyDiscount)
                .toList();
        System.out.println(rpgGames2);
        System.out.println("---------------------------------------------------------------------------------------");
        double sum = games.stream().filter(x-> x.getPrice()>100).mapToDouble(x->x.getPrice()).sum();
        System.out.printf("The sum of the games is = %.2f, that is, those games with prices higher than 100",sum);
        System.out.println();

        System.out.println("---------------------------------------------------------------------------------------");
        String custoBeneficio = games.stream().filter(x-> x.getRating()>9).min((x,y)-> x.getPrice().compareTo(y.getPrice())).map(x->x.getTitle()).orElse("Not found");
        System.out.println("Cheapeast game for with good rating is: "+custoBeneficio);

        System.out.println("---------------------------------------------------------------------------------------");
        Map<String, List<Game>> genre = games.stream().collect(Collectors.groupingBy(Game::getGenre));
        System.out.println(genre);

        System.out.println("---------------------------------------------------------------------------------------");
        Helper.printFilteredGames(games, g->g.getPrice()<80);

    }
}
