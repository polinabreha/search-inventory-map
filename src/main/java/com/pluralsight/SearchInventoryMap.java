package com.pluralsight;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class SearchInventoryMap {
    public static void main(String[] args) {
        // this method loads product objects into inventory
        loadInventory();
        Scanner scanner = new Scanner(System.in);

        

        System.out.print("What item are you interested in? ");
        String productName = scanner.nextLine();
        Products matchedProduct = inventory.get(productName);
        if (matchedProduct == null) {
            System.out.println("We don't carry that product");
            return;
        }
        System.out.printf("We carry %s and the price is $%.2f",
                matchedProduct.getName(), matchedProduct.getPrice());
    }


     public static HashMap<String, Products> inventory = new HashMap<>() ;

      public static HashMap<String, Products> loadInventory()  {
          try {
              BufferedReader bufferedReader = new BufferedReader(
                      new FileReader("src/main/resources/inventory.csv"));
              String line;
              while ((line = bufferedReader.readLine()) != null) {
                  String[] values = line.split("\\|");
                  int id = Integer.parseInt(values[0]);
                  String name = values[1];
                  double price = Double.parseDouble(values[2]);
                  Products product = new Products(id, name, price);
                  inventory.put(name, product);
              }
              bufferedReader.close();
          }catch (IOException e) {
              e.printStackTrace();
          }




         return inventory;
    }











}
