import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

interface Compute{
<<<<<<< HEAD
    int ComputePrice(int[] cart);
    void displayInventory();
    void displayInventory(String title);
    boolean checkInventory();
    void deductInventory(int[] cart);
}

class Computation implements Compute{
    int[] prices;
    int[] inventoryStock;
    String[] items;
    static int totalCustomers = 0;
=======
        int ComputePrice(int[] cart);
        void displayInventory();
        void displayInventory(String title);
        boolean checkInventory();
        void deductInventory(int[] cart);
}

class Computation implements Compute{
        int[] prices;
        int[] inventoryStock;
        String[] items;
        static int totalCustomers = 0;
>>>>>>> f352300276156f14c0368fc5fb2105f1ee87d214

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
        System.out.println("==========================");
        System.out.println("Current Inventory:");
        for(int i = 0; i < items.length; i++){
            System.out.println(items[i] + ": " + inventoryStock[i]);
            }
        }

    public void displayInventory(String title){
        System.out.println("==========================");
        System.out.println(title);
        for(int i = 0; i < items.length; i++){
            System.out.println(items[i] + ": " + inventoryStock[i]);
            }
        }

        public void displayInventory(String title){
                System.out.println("==========================");
                System.out.println(title);
                for(int i = 0; i < items.length; i++){
                        System.out.println(items[i] + ": " + inventoryStock[i]);
                }
        }
        
    public void deductInventory(int[] cart){
        for(int i = 0; i < cart.length; i++){
            inventoryStock[i] -= cart[i];
            }
        }

<<<<<<< HEAD
    public static void displayTotalCustomers(){
        System.out.println("Total customers served: " + totalCustomers);
    }
=======
        public static void displayTotalCustomers(){
                System.out.println("Total customers served: " + totalCustomers);
        }
>>>>>>> f352300276156f14c0368fc5fb2105f1ee87d214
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

<<<<<<< HEAD
            int[] cart = new int[items.length];
                        
            compute.displayInventory();
            System.out.println("");
            System.out.println("==========================");
            System.out.println("    Customer approaches   ");
            System.out.println("==========================");
=======
                        int[] cart = new int[items.length];
                        
                        compute.displayInventory();
                        System.out.println("");
                        System.out.println("==========================");
                        System.out.println("|   Customer approaches  |");
                        System.out.println("==========================");
>>>>>>> f352300276156f14c0368fc5fb2105f1ee87d214

            for(int i = 0; i < items.length; i++){
                int max = Math.min(3, inventoryStock[i]);
                cart[i] = r.nextInt(max + 1);
                if(cart[i] > 0){
                    System.out.println(cart[i] + " x " + items[i] + "  " + prices[i] + " = " + (cart[i] * prices[i]));
                }
            }
                                
            int exactSumPrice = compute.ComputePrice(cart);
            System.out.println("==========================");
            System.out.println("Total value of items: " + exactSumPrice);
            System.out.println("==========================");

            System.out.print("Enter total price: ");
            int inputSumPrice;

<<<<<<< HEAD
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
            } else{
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
            Computation.totalCustomers++;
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
=======
                        while(true){
                                try{
                                        inputSumPrice = s.nextInt();
                                        break;
                                }
                                catch(InputMismatchException e){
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
                                        }
                                        catch(InputMismatchException e){
                                                System.out.print("Invalid input, enter a whole number: ");
                                                s.next();
                                        }
                                }
                        }

                        int customersMoney = exactSumPrice + 500; //dapat random 0-500 pero wag na no?
                        int exactChange = customersMoney - exactSumPrice;

                        System.out.println("Customer pays: " + customersMoney);
                        System.out.print("Enter change: ");
                        int inputChange;

                        while(true){
                                try{
                                        inputChange = s.nextInt();
                                        break;
                                }
                                catch(InputMismatchException e){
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
                                        }
                                        catch(InputMismatchException e){
                                                System.out.print("Invalid input, enter a whole number: ");
                                                s.next();
                                         }
                                }
                        }

                        compute.deductInventory(cart);
                        System.out.println("Customer has been checked out.");
                        Computation.totalCustomers++;
                        Computation.displayTotalCustomers();
                        System.out.print("Display inventory? (y/n): ");

                        String choice = s.next();
                        if(choice.equalsIgnoreCase("y") || choice.equalsIgnoreCase("yes")){
                                compute.displayInventory("Updated Inventory:");
                        }
                        else{
                                System.out.println("Inventory not displayed.");
                        }
                }
                                s.close();
        }
}
>>>>>>> f352300276156f14c0368fc5fb2105f1ee87d214
