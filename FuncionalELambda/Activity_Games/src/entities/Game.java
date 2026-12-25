package entities;

public class Game {
    private String title;
    private String genre;
    private Double price;
    private Double rating;

    public Game(String title, String genre, Double price, Double rating) {
        this.title = title;
        this.genre = genre;
        this.price = price;
        this.rating = rating;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public Double getPrice() {
        return price;
    }
    public void setPrice(Double price) {
        this.price = price;
    }
    public Double getRating() {
        return rating;
    }
    public void setRating(Double rating) {
        this.rating = rating;
    }
    @Override
    public String toString() {
        return "Game [title=" + title + ", genre=" + genre + ", price=" + price + ", rating=" + rating + "]";
    }

}
