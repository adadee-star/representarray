import java.util.Scanner;

public class representarray {

    // Main method
    public static void main(String[] args) {
   
    //Create a scanner object to read input
    Scanner scn = new Scanner(System.in);

    // prompt user to enter the number of rows
    System.out.print("Enter number of rows: ");
    int rows = scn.nextInt();
    
    // prompt user to enter the number of columns
    System.out.print("Enter number of columns: ");
    int m = scn.nextInt();

    // create a 2D array with n rows and m columns
    int[][] array = new int[rows][m];

    // prompt user to enter elements of the array
    System.out.println("Enter elements of the array:");
    for(int i = 0; i < rows; i++) {
        for(int j = 0; j < m; j++) {
            array[i][j] = scn.nextInt();
        }
    }
    
    //print the 2D array in matrix form
    System.out.println("The entered 2D array is:");
    for(int i = 0; i < rows; i++) {
        for(int j = 0; j < m; j++) {
            System.out.print(array[i][j] + " ");
        }
        System.out.println();
    }

    scn.close();
    }

}