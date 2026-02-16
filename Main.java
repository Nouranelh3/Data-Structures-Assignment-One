import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) {

        int[] numbers = new int[150]; // Assuming a maximum of 100 numbers
        int size = 0; // To keep track of the number of elements in the array
        // Read numbers from the file and store them in the array
        try {
            File file = new File("A1input.txt");
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextInt()) {
                numbers[size] = scanner.nextInt();
                size++;
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
            return;
        }

        // Menu-driven interface
        Scanner input = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. Display array");
            System.out.println("2. Search for a number");
            System.out.println("3. Modify a number by index");
            System.out.println("4. Add a number");
            System.out.println("5. Delete a number by index");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    displayArray(numbers, size);
                    break;
                case 2:
                    System.out.print("Enter number to search: ");
                    int value = input.nextInt();
                    int index = searchNumber(numbers, size, value);

                    if (index != -1) {
                        System.out.println("Number found at index: " + index);
                    } else {
                        System.out.println("Number not found.");
                    }
                    break;
                case 3:
                    try{
                        System.out.print("Enter index to modify: ");
                        int modifyIndex = input.nextInt();
                        System.out.print("Enter new value: ");
                        int newValue = input.nextInt();
                        modifyIndex(numbers,size, modifyIndex, newValue);
                    } catch (Exception e) {
                        System.out.println("Error: Invalid index.");
                    }
                    break;
                case 4:
                    try {
                        System.out.print("Enter number to add: ");
                        int newNumber = input.nextInt();
                        size = addNumber(numbers, size, newNumber);
                    } catch (Exception e) {
                        System.out.println("Error adding number: " + e.getMessage());
                    }
                    break;
                case 5:
                    try {
                        System.out.print("Enter index to delete: ");
                        int deleteIndex = input.nextInt();
                        size = deleteNumber(numbers, size, deleteIndex);
                    } catch (Exception e) {
                        System.out.println("Error deleting number: " + e.getMessage());
                    }
                    break;
                case 6:
                    running = false;
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        input.close();

    }
    //PRE: valid size value that is less than or equal to the length of the array
    //POST: displays the elements of the array
    public static void displayArray(int[] arr, int size) {
        System.out.println("Index   |  Value");
        for (int i = 0; i < size; i++) {
            System.out.println(i + "          " + arr[i]);
        }
    }

    //PRE: valid size value that is less than or equal to the length of the array
    //POST: returns the index of the value if found, otherwise returns -1
    public static int searchNumber(int[] arr, int size, int value) {
        for (int i = 0; i < size; i++) {
            if (arr[i] == value) {
                return i;
            }
        }
        return -1;
    }

    //PRE: valid size value that is less than or equal to the length of the array, valid index value
    //POST: modifies the value at the specified index and prints the old and new values
    public static void modifyIndex(int[] arr, int size, int index, int newValue) {
        if (index >= 0 && index < size) {
            int oldValue = arr[index];
            arr[index] = newValue;
            System.out.println("Old value: " + oldValue);
            System.out.println("New value: " + newValue);
        } else {
            throw new ArrayIndexOutOfBoundsException("Index out of bounds.");
        }
    }

    //PRE: valid size value that is less than the length of the array
    //POST: adds the new number to the end of the array and returns the new size
    public static int addNumber(int[] arr, int size, int newNumber) {
        if (size >= arr.length) {
            System.out.println("Error: Array is full. Cannot add new number.");
            return size;
        } else {
            arr[size] = newNumber;
            System.out.println("Number " + newNumber + " added to the array.");
            return size + 1;
        }
            
    }

    //PRE: valid size value that is less than or equal to the length of the array, valid index value
    //POST: deletes the number at the specified index and returns the new size
    public static int deleteNumber(int[] arr, int size, int index) {
        if (index >= 0 && index < size) {
            for (int i = index; i < size - 1; i++) {
                arr[i] = arr[i + 1];
            }
            System.out.println("Number at index " + index + " deleted from the array.");
            return size - 1;
        } else {
            throw new ArrayIndexOutOfBoundsException("Index out of bounds.");
        }
    } 
    
}
