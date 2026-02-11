// Concrete Class 2
public class ElectronicDevice extends Product {
    
    private String model;
    private String brand;

    public ElectronicDevice() {
        this.model = "";
        this.brand = "";
    }

    public ElectronicDevice(String model, String brand, String name, double price) {
        super(name, price);
        this.model = model;
        this.brand = brand;
    }

    
    
    public void setModel(String model) {
        this.model = model;
    }

    public String getModel() {
        return this.model;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return this.brand;
    }

    @Override
    public String toString() {
        return  super.toString() +  ", ElectronicDevice{" + "model=" + model + ", brand=" + brand + '}';
    }

        
    @Override
    public void display() {
        System.out.println("Name: " + getName());
        System.out.println("Price: $" + getPrice());
        System.out.println("Model: " + model);
        System.out.println("Brand: " + brand);
    }
}
