
public class Computation extends Data {

    public Computation(int[] prices, int[] inventoryStock, String[] items) {
        super(prices, inventoryStock, items);
    }

    public void displayPriceList() {
        System.out.println("");
        System.out.println("======  PRICE LIST  ======");
        for (int i = 0; i < getItemCount(); i++) {
            System.out.println(getItem(i) + " - " + getPrice(i));
        }
    }

    public int ComputePrice(int[] cart) {
        int sum = 0;
        for (int i = 0; i < cart.length; i++) {
            sum += getPrice(i) * cart[i];
        }
        return sum;
    }

    public boolean checkInventory() {
        int totalStock = 0;
        for (int i = 0; i < getItemCount(); i++) {
            totalStock += getStock(i);
        }
        return totalStock == 0;
    }

    public void displayInventory() {
        System.out.println("==========================");
        System.out.println("Current Inventory:");
        for (int i = 0; i < getItemCount(); i++) {
            System.out.println(getItem(i) + ": " + getStock(i));
        }
    }

    public void displayInventory(String showInventory) {
        System.out.println("==========================");
        System.out.println(showInventory);
        for (int i = 0; i < getItemCount(); i++) {
            System.out.println(getItem(i) + ": " + getStock(i));
        }
    }

    public void deductInventory(int[] cart) {
        for (int i = 0; i < cart.length; i++) {
            updateStock(i, cart[i]);
        }
    }

    public static void displayTotalCustomers() {
        System.out.println("Total customers served: " + getTotalCustomers());
    }
}
