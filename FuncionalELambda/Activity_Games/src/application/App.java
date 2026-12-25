package application;

import java.util.Arrays;
import java.util.List;

import entities.Game;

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
        
        List<String> indieGames = games.stream().filter(x->x.getGenre().equals("Indie")).filter(x-> x.getRating()>=9.5).map(x->x.getTitle()).toList();
        System.out.println("Indie games with rating equal or higher than 9.5: ");
        indieGames.forEach(System.out::println);
        System.out.println("---------------------------------------------------------------------------------------");
        
    }
}
