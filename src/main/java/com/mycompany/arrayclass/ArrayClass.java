/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arrayclass;

import java.util.Arrays;

/**
 *
 * @author yusra
 */
public class ArrayClass {

    public static void main(String[] args) 
    {
        /* Intro to Array classes using the java.util.Arrays class 
        Important to use this class as it provides inbuilt methods to help
        work with arrays. 
        
        Some method we will look into:
        * 1. Arrays.fill(array, value) 
        *
        * 2. Arrays.sort(array)
        *
        * 3. Arrays.binarySearch(array, key)
        *
        * 4. Arrays.equals(array1, array2)
        *
        * 5. Range-based methods:
        *
        * 6. Arrays.parallelSort(array)*/
        
        // Declare and initialize an integer array of size 7
        int[] numbers = new int[7];
        
        //1. Fills the array with 5's. saves us from manually looping and setting each element
        Arrays.fill(numbers, 5);
        System.out.println("Array after Arrays.fill(numbers, 5) " + Arrays.toString(numbers));
        
        //Lets update the array and change element 2 = 10 element 3 = 4
        numbers[1] = 10;
        numbers[2] = 4;
        System.out.println("Array after update: " + Arrays.toString(numbers));
        
        //2. Sorting arrays in asending order. Uses a high end algorithm
        Arrays.sort(numbers);
        System.out.println("Array after sorting: " + Arrays.toString(numbers));
        
        //3. 
        int key = 10; //this is the value you want to search for in the array
        int index = Arrays.binarySearch(numbers, key);//binarySearch searches the array for this number returns the index if found
        
        if (index >= 0) 
        {
            System.out.println("Found " + key + " at index " + index);
        } 
        else 
        {
            System.out.println(key + " not found in the array.");
        }
        
        //4. Compare two arrays for equality 
        
        int[] numbersCopy = Arrays.copyOf(numbers, numbers.length);//second array is copy of the 1st array
        boolean areEqual = Arrays.equals(numbers, numbersCopy); //compare if both arrays have same length and values at corresponding index. Returns true or false
        System.out.println("numbers and numbersCopy are equal: " + areEqual);
        
        //5. Sorting a range of the array (from index 1 to 5)
        int[] agesArray = {7, 2, 5, 8, 3, 6, 1};
        System.out.println("Original agesArray: " + Arrays.toString(agesArray));
        Arrays.sort(agesArray, 1, 5); //only sorted from index 1 to 5 (does not include 5) meaning sorts till index 4
        System.out.println("After Arrays.sort(agesArray, 1, 5): " + Arrays.toString(agesArray));
        
        
         /*
         * Activity:
         * 1. Declare and initialize an integer array named 'inventory' with stock levels:
         *    {48, 45, 50, 43, 40, 38, 35}
         * 
         * 2. Print the current inventory array (use array classes).
         *
         * 3. Sort the inventory array in ascending order and print it .
         * 
         * 4. Use binarySearch to check if stock level 40 exists in the array,
         *    and print the search result (index or not found message).
         * 
         * 5. Create a snapshot (copy) of the sorted inventory array before any changes.
         *    
         * 6. Simulate a stock update by modifying the stock level for the second day.
         *
         * 7. Use Arrays class methods to compare the snapshot with the updated inventory array,
         *    and print whether the arrays are still equal or have changed.
         */
        int[] inventory = {48, 45, 50, 43, 40, 38, 35};
        
        // 2. Print the current inventory array
        System.out.println("Current inventory: " + Arrays.toString(inventory));
        
        // 3. Sort the inventory in ascending order
        Arrays.sort(inventory);
        System.out.println("Sorted inventory: " + Arrays.toString(inventory));
        
        // 4. Use binarySearch to check if stock level 40 exists
        int searchValue = 40;
        int index1 = Arrays.binarySearch(inventory, searchValue);
        if (index1 >= 0)
        {
            System.out.println("Stock level " + searchValue + " found at index: " + index1);
        } else 
        {
            System.out.println("Stock level " + searchValue + " not found.");
        }
        
        //5. Create a snapshot copy of the inventory
        int[] inventorySnapshot = Arrays.copyOf(inventory, inventory.length);

        // Simulate an update: reduce the inventory on the second day (index 1) by 5
        inventory[1] -= 5;

       System.out.println("Updated info" + Arrays.toString(inventory));
        // Check if inventory has changed compared to the snapshot
        if (Arrays.equals(inventory, inventorySnapshot)) 
        {
            System.out.println("Inventory has not changed since last snapshot.");
        } 
        else
        {
            System.out.println("Inventory has changed! Update detected.");
        }
    }
}

