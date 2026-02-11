// Abstract Class
public abstract class Product implements Sellable {

    private String name;
    protected double price;
    
    public Product() {
        this.name = "";
        this.price = 0;
    }

    
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
        
    
    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public double getPrice() {
        return this.price;
    }

    @Override
    public String toString() {
        return "Product{" + "name=" + name + ", price=" + price + '}';
    }
    

    @Override
    public abstract void display();
}
