import java.util.Scanner; //reading input

public class searchArr {
    public static void main(String[] args) {

        // Declare and initialize array
        int[] arr = new int[5];
        int nElems = 5;

        Scanner num = new Scanner(System.in);

        System.out.println("Enter 5 values: ");

        // Store user inputs in the array
        for (int i = 0; i < nElems; i++) {    // 0 1 2 3 4
            arr[i] = num.nextInt();
        }

        // Display the values
        System.out.println("Before: ");
        for (int j = 0; j < arr.length; j++) {
            System.out.print(arr[j] + " ");
        }

        // Ask user which value they need to search
        System.out.println("\nEnter VAL of the element to search: ");
        int val = num.nextInt();

    //    int j;

        // Search for the value
        for (int j = 0; j < arr.length; j++) {
            if (arr[j] == val){
                System.out.println("\nValue is found.Index is: " + j);
                break;
            } 
        }

        // handling errors
        // Check if the value was found
        // if (j == nElems) {
        //     System.out.println("\nNot found in the list.");
        // } else {
        //     System.out.println("\nIndex is: " + j);
        // }

    }
}
