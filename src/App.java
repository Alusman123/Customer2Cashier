import java.util.Random;
import java.util.Scanner;


interface Compute{
        int ComputePrice(int[] cart);
        
        void displayInventory();
        
        boolean checkInventory();

        void deductInventory(int[] cart);
}
class Computation implements Compute{
        int[] prices;
        int[] inventoryStock;
        String[] items;
        
        public Computation(int[] prices, int[] inventoryStock, String[] items){ // gets values from the main method
                this.prices = prices;
                this.inventoryStock = inventoryStock;
                this.items = items; }
        
        public int ComputePrice(int[] cart){    // compute TOTAL PRICE of items in the cart
                int sum = 0;
                for(int i = 0; i < cart.length; i++){
                        sum += prices[i] * cart[i];
                }
                return sum; // return the TOTAL PRICE
        }

        public boolean checkInventory(){        // check if the INVENTORY is EMPTY
                int totalStock = 0;
                for(int i = 0; i < inventoryStock.length; i++){
                        totalStock += inventoryStock[i];
                }
                return totalStock == 0; // return true if inventory is empty, false otherwise
        }
        

        public void displayInventory(){         // display the INVENTORY STOCK
                System.out.println("Current Inventory:");
                for(int i = 0; i < items.length; i++){
                       System.out.println(items[i] + ": " + inventoryStock[i]);
                }
        }

        public void deductInventory(int[] cart){
                                                // deduct items from INVENTORY based on CART ITEMS
                
               }       
}

public class App{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        Random r = new Random();

        String[] items = {"Milk", "Bread", "Cereal", "Soda", "Chips"}; //dapat daw 50 items in total tas 4 classifications ng items
        int[] prices = {1, 1, 1, 1, 1};
        int[] inventoryStock = {1, 1, 1, 1, 1}; // gawin mo muna 1 lahat para madali lang itest
        
        Compute compute = new Computation(prices, inventoryStock, items);
        /*
        while(true){
        
        check if the inventory is empty (checkInventory)
        it will generate a random customers items cart
        it will compute the exactSumPrice of customers cart using the compute interface
        check inputSumPrice (loop it until correct)
        Compute the customers money and exactChange
        Check InputChange (loop it until correct)
        deduct the items from the inventory stock  (deductInventory)*/

        s.close();
    }
}

