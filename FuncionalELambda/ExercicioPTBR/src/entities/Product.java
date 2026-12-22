package entities;

public class Product {
    private String name;
    private String categoria;
    private Double price;
    public Product(String name, String categoria, Double price) {
        this.name = name;
        this.categoria = categoria;
        this.price = price;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public Double getPrice() {
        return price;
    }
    public void setPrice(Double price) {
        this.price = price;
    }
    @Override
    public String toString() {
        return "Product [name=" + name + ", categoria=" + categoria + ", price=" + price + "]";
    }
    
}
