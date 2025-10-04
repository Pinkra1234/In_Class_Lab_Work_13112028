//This program performs some tasks in a given array
import java.util.Arrays;
import java.util.Scanner;
public class ArraysLabWork {
    public static void main(String[] args){
        int[] Array = {2, 5, 8, 3, 4, 6, 10, 15, 20, 1, 11};
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an element in the array: ");
        int number = input.nextInt();
        for(int j = 0; j < Array.length; j++) {
            if (Array[j] == number) {
                System.out.println(j);
                break;
            }
        }

//Task 2: Swapping of two values
       int o = 3;
       int j = 6;
       int Swap =Array[o];
       Array[o] =Array[j];
       Array[j] = Swap;
       System.out.println("The new Array after swapping: " + Arrays.toString(Array));


//Task 3
        int [] Ascending = Array.clone();
        Arrays.sort(Array);
        System.out.println("Ascending elements in the Array: " + Arrays.toString(Array));

        System.out.println(" ");
        int[] Descending = Ascending.clone();
        for (int i = 0; i < Descending.length / 2; i++) {
            int arrayElements = Descending[i];
            Descending[i] = Descending[Descending.length - 1 - i];
            Descending[Descending.length - 1 - i] = arrayElements;
        }
        System.out.println("Descending order: " + Arrays.toString(Descending));



//Task 4
        System.out.print(" ");
        int value = 11;
        boolean found = false;
        for (int i = 0; i < Array.length; i++) {
            if (Array[i] == value) {
                System.out.println("Linear search: Found the element " + value + " at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Linear search: The value " + value + " was not found at all");
        }


//Task 5
        int Number = 6;
        int element1 = 0, element2 = Ascending.length - 1;
        while (element1 <= element2) {
            int index = (element1 + element2) / 2;
            if (Ascending[index] == Number) {
                System.out.println("Binary search: Found the element " + Number + " at index " + index);
                break;
            } else if (Ascending[index] < Number) {
                element1 = index + 1;
            } else {
                element2 = index - 1;
            }
        }
        if (element1 > element2) {
            System.out.println("Binary search: The value " + Number + " was not found at all");
        }



    }
}
