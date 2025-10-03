// Interface
interface Sellable {
    void displayItemDetails();
    double getPrice();
}

// Abstract Class
abstract class Product implements Sellable {
    String name;
    String category;
    double price;

    Product(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    abstract double calculateDiscount();

    public double getPrice() {
        return price - calculateDiscount();
    }
}

// Electronic Item
class ElectronicItem extends Product {
    ElectronicItem(String name, double price) {
        super(name, "Electronics", price);
    }

    double calculateDiscount() {
        return price * 0.10; // 10% discount
    }

    public void displayItemDetails() {
        System.out.println("Item: " + name);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("Discounted Price: " + getPrice());
    }
}

// Main Class
public class Assignment3_3 {
    public static void main(String[] args) {
        Sellable item1 = new ElectronicItem("Laptop", 50000);
        item1.displayItemDetails();
    }
}

