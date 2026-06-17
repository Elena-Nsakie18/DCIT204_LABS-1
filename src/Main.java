import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the size of your array: ");
        int size = input.nextInt();

        int[] arr = new int[size];

        for(int i = 0; i < size ; i++){
            System.out.println("Enter element " + (i+1) + ": ");
           arr[i]  = input.nextInt();
        }
        Arrays.sort(arr);

        System.out.println("The sorted array is: " + Arrays.toString(arr));


        System.out.print("Enter target value: ");
        int target = input.nextInt();

        int linearSearch = Algorithm.linearSearch(arr, target);
        System.out.println("Linear Search Result: ");

        if(linearSearch == -1){
            System.out.println(target + " is not found");
        }else {
            System.out.println("Target found at index " + linearSearch);
        }

        int binarySearch = Algorithm.binarySearch(arr, target);
        System.out.println("Binary Search Result: ");
        if(binarySearch == -1){
            System.out.println(target + " is not found");
        }   else {
            System.out.println("Target found at index " + binarySearch);
        }
    }
}