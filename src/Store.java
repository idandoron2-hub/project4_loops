public class Store
{
    private String storeName;
    private Product[] products;
    private int[] soldCount;
    private int productCount;

    public Store(String storeName, int capacity) {
        this.storeName = storeName;
        this.products = new Product[capacity];
        this.soldCount = new int[capacity];
        for (int i = 0; i < capacity; i++)
            this.soldCount[i] = 0;
        this.productCount = 0;
        this.productCount = 0;
    }
    public boolean addProduct(Product product) {
        if (product == null || productCount >= products.length)
            return false;
        if (findProductIndex(product.getId()) != -1)
            return false;

        products[productCount] = product;
        productCount++;
        return true;
    }

    public int findProductIndex(int id) {
        int index = -1;
        int i = 0;
        while (i < productCount) {
            if (products[i].getId() == id) {
                index = i;
                break;
            }
            i++;
        }
        return index;
    }

    public boolean sellProduct(int id, int quantity) {
        int index = findProductIndex(id);
        if (index == -1)
            return false;

        if (products[index].sell(quantity)) {
            soldCount[index] += quantity;
            return true;
        }
        return false;
    }

    public void printAvailableProducts() {
        for (int i = 0; i < productCount; i++) {
            if (products[i].getStock() == 0)
                continue;
            System.out.println(products[i].getInfo());
        }
    }

    public void printSalesReport() {
        System.out.println(storeName);
        for (int i = 0; i < productCount; i++) {
            System.out.println(products[i].getName() + ": " + soldCount[i]);
        }
    }

    public int getTotalUnitsSold() {
        int total = 0;
        for (int i = 0; i < productCount; i++)
            total += soldCount[i];
        return total;
    }
}
