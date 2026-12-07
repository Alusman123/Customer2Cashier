import java.util.Random;
import java.util.Scanner;


interface Compute{
        void deductInventory(int[] cart);

        void displayInventory();

        boolean checkInventory();
}
class Computation implements Compute{
        int[] prices;
        int[] inventoryStock;
        String[] items;
        
        public Computation(int[] prices, int[] inventoryStock, String[] items){ // get values
                this.prices = prices;
                this.inventoryStock = inventoryStock;
                this.items = items; }
        
        public int Computing(int[] cart){
                // compute TOTAL PRICE of items in the cart
                return 0; // return the TOTAL PRICE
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
<<<<<<< HEAD
        
=======
>>>>>>> c5472b664675242c45969333b4477b9091455cbe
        The computation and conditional will be added here.
        check if the inventory is empty 
        it will generate a random customers items cart
        it will compute the exactSumPrice using the computing interface
        check inputSumPrice (loop it until correct)
        Compute the customers money and exactChange
        Check InputChange (loop it until correct)
<<<<<<< HEAD
        deduct the items from the inventory stock  */
=======
        deduct the items from the inventory stock
        
        }
        */
>>>>>>> c5472b664675242c45969333b4477b9091455cbe
    }
}
