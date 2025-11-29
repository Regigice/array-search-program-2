import java.util.Scanner;
public class Main {

// arrays = searching an array


    public static void main(String[] args){

      Scanner scanner = new Scanner(System.in);

        int[] numbers = {1, 2, 3, 6, 9, 11, 23};
        String[] fruits = {"Apple", "Orange", "banana"};
        boolean isFound = false;
        String target;

        System.out.print("enter a fruit to search for: ");
        target = scanner.nextLine();


        for(int i = 0; i < fruits.length; i++){

            if (fruits[i].equals(target)) {

                System.out.println("Element found at index " + i);
                isFound = true;
                break;
            }

        }

        if(!isFound){

            System.out.println("element not found in the array");

        }
        scanner.close();
    }
}
