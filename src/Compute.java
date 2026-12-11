public interface Compute {
    int ComputePrice(int[] cart);
    void displayInventory();
    void displayInventory(String showInventory);
    boolean checkInventory();
    void deductInventory(int[] cart);
    int getStock(int index);
    void displayPriceList();
}
