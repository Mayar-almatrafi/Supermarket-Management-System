// Concrete Class 1
public class Grocery extends Product {
    
    private String category;
    private int quantity;

    public Grocery() {
        this.category = "";
        this.quantity = 0;
    }
    public Grocery(String category, int quantity, String name, double price) {
        super(name, price);
        this.category = category;
        this.quantity = quantity;
    }

    

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCategory() {
        return this.category;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return this.quantity;
    }

    @Override
    public void display() {
        System.out.println("Name: " + getName());
        System.out.println("Price: $" + getPrice());
        System.out.println("Category: " + category);
        System.out.println("Quantity: " + quantity);
    }

    @Override
    public String toString() {
        return super.toString() + ", Grocery{" + "category=" + category + ", quantity=" + quantity + '}';
    }
            
    
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Grocery) {
            Grocery other = (Grocery) obj;
            return this.getName().equals(other.getName()) && this.getPrice() == other.getPrice();
        }
        return false;
    }
}
