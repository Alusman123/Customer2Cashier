import java.util.InputMismatchException;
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
                        if(compute.checkInventory()){
                                System.out.println("Inventory is empty");
                                break;
                        }

                        int[] cart = new int[items.length];
                        System.out.println("==========================");
                        System.out.println("|   Customer approaches  |");
                        System.out.println("==========================");

                        for(int i = 0; i < items.length; i++){
                                int max = Math.min(3, inventoryStock[i]);
                                cart[i] = r.nextInt(max + 1);
                                if(cart[i] > 0){
                                        System.out.println(cart[i] + " x " + items[i] + " | " + prices[i]
                                                + " = " + (cart[i] * prices[i]) + "      |");
                                        }
                                }
                                
                        int exactSumPrice = compute.ComputePrice(cart);
                        System.out.println("==========================");
                        System.out.println("Total value of items: " + exactSumPrice+"|");
                        System.out.println("==========================");

                        System.out.print("Enter total price: ");
                        int inputSumPrice;
                        while(true){
                                try{
                                        inputSumPrice = s.nextInt();
                                        break;
                                }catch(InputMismatchException e){
                                        System.out.print("Invalid input, enter a whole number: ");
                                        s.next(); // discard the bad input
                                }
                        }
                                
                                }
                s.close();
        }
}