import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

interface Compute{
    int ComputePrice(int[] cart);
    void displayInventory();
    void displayInventory(String showInventory);
    boolean checkInventory();
    void deductInventory(int[] cart);
    int getStock(int index);
    void displayPriceList();
}

abstract class Data implements Compute{
    private int[] prices;
    private int[] inventoryStock;
    private String[] items;
    private static int totalCustomers = 0;

    public static void addCustomer(){
        totalCustomers++;
    }

    public static int getTotalCustomers(){
        return totalCustomers;
    }

    public Data(int[] prices, int[] inventoryStock, String[] items){
        this.prices = prices;
        this.inventoryStock = inventoryStock;
        this.items = items;
    }

    public abstract void displayPriceList();

    public int getStock(int index){
        return inventoryStock[index];
    }

    public int getPrice(int index){
        return prices[index];
    }

    public String getItem(int index){
        return items[index];
    }

    public int getItemCount(){
        return items.length;
    }

    public void updateStock(int index, int quantity){
        inventoryStock[index] -= quantity;
    }
}

class Computation extends Data{

    public Computation(int[] prices, int[] inventoryStock, String[] items){
        super(prices, inventoryStock, items);
    }

    public void displayPriceList(){
        System.out.println("");
        System.out.println("======  PRICE LIST  ======");
        for(int i = 0; i < getItemCount(); i++){
            System.out.println(getItem(i) + " - " + getPrice(i));
        }
    }

    public int ComputePrice(int[] cart){
        int sum = 0;
        for(int i = 0; i < cart.length; i++){
            sum += getPrice(i) * cart[i];
        }
        return sum;
    }

    public boolean checkInventory(){
        int totalStock = 0;
        for(int i = 0; i < getItemCount(); i++){
            totalStock += getStock(i);
        }
        return totalStock == 0;
    }

    public void displayInventory(){
        System.out.println("==========================");
        System.out.println("Current Inventory:");
        for(int i = 0; i < getItemCount(); i++){
            System.out.println(getItem(i) + ": " + getStock(i));
        }
    }

    public void displayInventory(String showInventory){
        System.out.println("==========================");
        System.out.println(showInventory);
        for(int i = 0; i < getItemCount(); i++){
            System.out.println(getItem(i) + ": " + getStock(i));
        }
    }

    public void deductInventory(int[] cart){
        for(int i = 0; i < cart.length; i++){
            updateStock(i, cart[i]);
        }
    }

    public static void displayTotalCustomers(){
        System.out.println("Total customers served: " + getTotalCustomers());
    }
}

public class Main{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        Random r = new Random();

        String[] items = {"Milk", "Bread", "Cereal", "Soda", "Chips"};
        int[] prices = {50, 90, 150, 80, 30};
        int[] inventoryStock = {20, 20, 20, 20, 20};

        Compute compute = new Computation(prices, inventoryStock, items);
        compute.displayInventory();

        while(true){
            if(compute.checkInventory()){
                System.out.println("Inventory is empty");
                break;
            }

            compute.displayPriceList();

            System.out.println("");
            System.out.println("    Customer approaches   ");
            System.out.println("");

            int[] cart = new int[items.length];

            for(int i = 0; i < items.length; i++){
                int max = Math.min(3, compute.getStock(i));
                cart[i] = r.nextInt(max + 1);

                if(cart[i] > 0){
                    System.out.println(cart[i] + " x " + items[i] + " -> " + prices[i] + " = " + (cart[i] * prices[i]));
                }
            }

            int exactSumPrice = compute.ComputePrice(cart);
            System.out.println("==========================");
            System.out.println("Total value of items: " + exactSumPrice);
            System.out.println("==========================");

            System.out.print("Enter total price: ");
            int inputSumPrice;

            while(true){
                try{
                    inputSumPrice = s.nextInt();
                    break;
                }catch(InputMismatchException e){
                    System.out.print("Invalid input, enter a whole number: ");
                    s.next();
                }
            }

            while(inputSumPrice != exactSumPrice){
                System.out.print("Incorrect sum, enter the correct sum: ");

                while(true){
                    try{
                        inputSumPrice = s.nextInt();
                        break;
                    }catch(InputMismatchException e){
                        System.out.print("Invalid input, enter a whole number: ");
                        s.next();
                    }
                }
            }

            int customersMoney;

            if(exactSumPrice < 500){
                customersMoney = 500;
            }else if(exactSumPrice < 1000){
                customersMoney = 1000;
            }else{
                customersMoney = ((exactSumPrice / 1000) + 1) * 1000;
            }

            int exactChange = customersMoney - exactSumPrice;

            System.out.println("Customer pays: " + customersMoney);
            System.out.print("Enter change: ");

            int inputChange;

            while(true){
                try{
                    inputChange = s.nextInt();
                    break;
                }catch(InputMismatchException e){
                    System.out.print("Invalid input, enter a whole number: ");
                    s.next();
                }
            }

            while(inputChange != exactChange){
                System.out.print("Incorrect change, enter the correct change: ");

                while(true){
                    try{
                        inputChange = s.nextInt();
                        break;
                    }catch(InputMismatchException e){
                        System.out.print("Invalid input, enter a whole number: ");
                        s.next();
                    }
                }
            }

            compute.deductInventory(cart);

            System.out.println("");
            System.out.println("Customer has been checked out.");

            Data.addCustomer();
            Computation.displayTotalCustomers();

            System.out.println("");
            System.out.print("Display inventory? (y/n): ");

            String choice = s.next();

            if(choice.equalsIgnoreCase("y") || choice.equalsIgnoreCase("yes")){
                compute.displayInventory("Updated Inventory:");
            }else{
                System.out.println("Inventory not displayed.");
            }
        }

        s.close();
    }
}