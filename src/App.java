import java.util.Random;
import java.util.Scanner;

interface Compute{
        int ComputePrice(int[] cart);\
        void displayInventory();
        boolean checkInventory();
        void deductInventory(int[] cart);
}

class Computation implements Compute{
        int[] prices;
        int[] inventoryStock;
        String[] items;

        public Computation(int[] prices, int[] inventoryStock, String[] items){
                this.prices = prices;
                this.inventoryStock = inventoryStock;
                this.items = items;
        }

        public int ComputePrice(int[] cart){ 
                int sum = 0;
                for(int i = 0; i < cart.length; i++){
                        sum += prices[i] * cart[i];
                }
                return sum;
        }

        public boolean checkInventory(){
                int totalStock = 0;
                for(int i = 0; i < inventoryStock.length; i++){
                        totalStock += inventoryStock[i];
                }
                return totalStock == 0;
        }

        public void displayInventory(){
                System.out.println("Current Inventory:");
                for(int i = 0; i < items.length; i++){
                        System.out.println(items[i] + ": " + inventoryStock[i]);
                }
        }
        
        public void deductInventory(int[] cart){
                for(int i = 0; i < cart.length; i++){
                        inventoryStock[i] -= cart[i];
                }
        }
}

public class App{
        public static void main(String[] args){
                Scanner s = new Scanner(System.in);
                Random r = new Random();

                String[] items = {"Milk", "Bread", "Cereal", "Soda", "Chips"};
                int[] prices = {50, 90, 150, 80, 30};
                int[] inventoryStock = {20, 20, 20, 20, 20};

                Compute compute = new Computation(prices, inventoryStock, items);

                while(true){
                s.close();
        }
}