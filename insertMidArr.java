// insert element into the middle of an array 
// Shift to get an empty space

// import java.util.Scanner;

public class insertMidArr {
    public static void main( String [] args){

    //dec and ini
     int [] arr = new int[10];
     int nElems = 5;
     
         arr[0] = 10;
         arr[1] = 20;
         arr[2] = 30;
         arr[3] = 40;
         arr[4] = 50; // give 5 values directly to the array

         arr[7] =80;
        
   //   Scanner sc = new Scanner(System.in);

   //   System.out.println("Enter 5 values: ");

    //store usert inputs in an array
   //   for(int i=0; i<nElems; i++){    // 0 1 2 3 4
   //      arr[i] = sc.nextInt();
   //   }

     //display those values
     System.out.println("Before insert: ");
     for(int j=0; j<arr.length; j++){ 
        System.out.print(arr[j] + " ") ;
     }

    //  System.out.print("\n"+ arr.length) ;

   //   System.out.println("\n" + "No of Elements " + nElems);

   //ask from user to where they need to put new element (index)
   //   System.out.println("\n Enter POS of new element: ");
   //   int pos = sc.nextInt();

      int pos = 2;  //this is the index no that you want to get an space

   //    System.out.println("\n Enter VAL of new element: ");
   //   int val = sc.nextInt();
   
      int val = 25; // this the new value you store in index 2

     //shifting to get an empty space(from the end) *** important
      for(int I = nElems-1 ; I>=pos ; I--){
         arr[I+1] = arr[I];
      }

      arr[pos]= val;
      // nElems++;

      // System.out.println();
      
      //display those values
     System.out.println("After insert: ");
     for(int j=0; j<arr.length; j++){
        System.out.print(arr[j] + " ") ;
     }

     
   //   System.out.println("\nNo of Elements " + nElems);

    }
}
