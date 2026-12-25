package util;

import java.util.function.Function;

import entities.Game;

public class Discount implements Function<Game, Game> {

    @Override
    public Game apply(Game g) {
        double x = g.getPrice() *0.8;
        return new Game(g.getTitle(), g.getGenre(), x, g.getRating());
    }

}
