import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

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