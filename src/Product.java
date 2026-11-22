public class Product
{
    private int id;
    private String name;
    private double price;
    private int stock;
    private static int nextId = 1000;

    public Product(String name, double price, int stock)
    {
        if (name != null && !name.equals(""))
            this.name = name;
        else
            this.name = "Unknown";

        if (price <= 0)
            this.price = 1.0;
        else
            this.price = price;

        if (stock >= 0)
            this.stock = stock;
        else
            this.stock = 0;

        this.id = nextId;
        nextId++;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public boolean setName(String name) {
        if (name == null)
            return false;
        name = name.trim();
        if (name.equals(""))
            return false;
        this.name = name;
        return true;
    }

    public boolean setPrice(double price) {
        if (price <= 0)
            return false;
        this.price = price;
        return true;
    }

    public boolean setStock(int stock) {
        if (stock < 0)
            return false;
        this.stock = stock;
        return true;
    }

    public boolean sell(int quantity) {
        if (quantity <= 0 || quantity > stock)
            return false;
        stock -= quantity;
        return true;
    }

    public String getInfo() {
        return "ID: " + id + ", Name: " + name + ", Price: " + price + ", Stock: " + stock;
    }

    public static int getNextId() {
        return nextId;
    }

}
