// Printing elements of a 2 Dimensional Array

public class multyArr {
    public static void printMatrix( int [ ][ ] arr ) {
        for( int i = 0; i < arr.length; i++ ) // go through rows 
        {
            if( arr[ i ] == null )
                System.out.println( "(null)" );
            else
            {
            for( int j = 0; j < arr[i].length; j++ ) // go through columns 
                System.out.print( arr[ i ][ j ] + " " );
                System.out.println( );
            }
        }
    }

    // public static void printMatrixS( String [ ][ ] arr ) {
    //     for( int i = 0; i < arr.length; i++ ) // go through rows 
    //     {
    //         if( arr[ i ] == null )
    //             System.out.println( "(null)" );
    //         else
    //         {
    //         for( int j = 0; j < arr[i].length; j++ ) // go through columns 
    //             System.out.print( arr[ i ][ j ] + " " );
    //             System.out.println( );
    //         }
    //     }
    // }

    public static void main( String [ ] args ){
        // declare arrays that you want to print
        int [ ][ ] a = { { 1, 2 }, { 3, 4 }, { 5, 6 } };
        int [ ][ ] b = { { 1, 2 }, null, { 5, 6 } };
        int [ ][ ] c = { { 1, 2 }, { 3, 4, 5 }, { 6 } };

        // int d [][];
        // d = new int[2][2];

        //assign values to d array

        // String [ ][ ] e = { { "Amal", "kamal" }, null, { "Nimal", "Sunil" } };

        System.out.println( "a: " ); 
        printMatrix( a ); // calling above method, passing array 'a'

        System.out.println( "b: " ); 
        printMatrix( b ); // calling above method, passing array 'b'

        System.out.println( "c: " ); 
        printMatrix( c ); // calling above method, passing array 'c'

        // System.out.println( "d: " ); 
        // printMatrix( d ); // calling above method, passing array 'c'

        // System.out.println( "e: " ); 
        // printMatrixS( e ); // calling above method, passing array 'c'
    }
}