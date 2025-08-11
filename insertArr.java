// insert element to an array (direct) --> no shifting
// will be replaced previous value

public class insertArr {
    public static void main( String [] args){

    //dec and ini
     int [] arr = {10,20,30,40,50,60,70,80};

    //  display 
    System.out.println("Before insert");
     for(int i=0 ; i < arr.length; i++ ){
        System.out.print(arr[i] + " ");
    }

   
    //insert into 1st index
    arr[1]=22;  // replacing

    //display
    System.out.println("\nAfter insert");
     for(int i=0 ; i < arr.length; i++ ){
        System.out.print(arr[i] + " ");
    }

    }
}
