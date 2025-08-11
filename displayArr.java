// Print elements of an array

public class displayArr
 {
    public static void main( String [] args){

    //dec and ini both
    int [] arr = {10,20,30,40,50,60,70};

    // int [] arr; //dec
    // arr = new int[10]; // ini

    // arr[0] = 10;
    // arr[1] = 20;
    // arr[2] = 30;
    // arr[3] = 40;
    // arr[4] = 50;

    //access random index value ( O(1) time)
    System.out.print(arr[0]);


    // int nElems = 5; // if you want to print only 5 element

    // for(int i=0 ; i < arr.length; i++ ){
    //     System.out.print(arr[i] + " ");
    // }

    // if you want to print the whole array, replace nElems with 
    //  arr.length -->  7
    // i < arr.length;    from 0 th to 6 th index

    
}

}