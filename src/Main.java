//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
       Store s1 = new Store("toys store",3);
        Store store = new Store("My Store", 3);

        Product notebook = new Product("Notebook", 12.5, 3);
        Product pen = new Product("Pen", 4.0, 2);
        Product bottle = new Product("Bottle", 30.0, 0);

        System.out.println("Add Notebook: " + store.addProduct(notebook));
        System.out.println("Add Pen: " + store.addProduct(pen));
        System.out.println("Add Bottle: " + store.addProduct(bottle));

        Product extra = new Product("Extra", 5.0, 1);
        System.out.println("Add Extra (should fail): " + store.addProduct(extra));

        System.out.println("Sell 2 Notebook: " + store.sellProduct(notebook.getId(), 2));

        System.out.println("Sell 3 Pen (should fail): " + store.sellProduct(pen.getId(), 3));

        System.out.println("Sell 2 Pen: " + store.sellProduct(pen.getId(), 2));

        System.out.println("Set price -5 on Notebook (should fail): " + notebook.setPrice(-5));
        System.out.println("Notebook price is still: " + notebook.getPrice());

        System.out.println("\nAvailable products:");
        store.printAvailableProducts();

        System.out.println("\nSales report:");
        store.printSalesReport();
        System.out.println("Total units sold: " + store.getTotalUnitsSold());

        System.out.println("\nProduct IDs:");
        System.out.println("Notebook: " + notebook.getId());
        System.out.println("Pen: " + pen.getId());
        System.out.println("Bottle: " + bottle.getId());
        System.out.println("Extra: " + extra.getId());
        System.out.println("Next ID: " + Product.getNextId());

    }
}