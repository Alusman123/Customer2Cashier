
public abstract class Data implements Compute {
    private int[] prices;
    private int[] inventoryStock;
    private String[] items;
    private static int totalCustomers = 0;

    public static void addCustomer() {
        totalCustomers++;
    }

    public static int getTotalCustomers() {
        return totalCustomers;
    }

    public Data(int[] prices, int[] inventoryStock, String[] items) {
        this.prices = prices;
        this.inventoryStock = inventoryStock;
        this.items = items;
    }

    public abstract void displayPriceList();

    public int getStock(int index) {
        return inventoryStock[index];
    }

    public int getPrice(int index) {
        return prices[index];
    }

    public String getItem(int index) {
        return items[index];
    }

    public int getItemCount() {
        return items.length;
    }

    public void updateStock(int index, int quantity) {
        inventoryStock[index] -= quantity;
    }
}
