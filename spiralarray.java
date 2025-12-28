import java.util.Scanner;

public class spiralarray {

    // main method 
    public static void main (String[] args) {

        //create a Scanner object to read input
        Scanner scn = new Scanner(System.in);

        //prompt user for number of rows and columns
        System.out.print("Enter number of rows: ");
        int n = scn.nextInt();
        System.out.print("Enter number of columns: ");
        int m = scn.nextInt();

        // handle case where array dimensions are 0
        if (n == 0 || m == 0) {
           System.out.println("Array dimensions cannot be zero.");
            scn.close();
            return;
        }

        //create a 2D array to store elements
        int[][] arr = new int[n][m];

        // prompt the user to enter the 2D array elements
        System.out.println("Enter the elements of the array");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = scn.nextInt();
            }
        }

        // Initialize boundaries for spiral traversal
        int rmin = 0, cmin = 0, rmax = n - 1, cmax = m - 1;
        int count = 0;

        //preform spiral traversal
        System.out.println("Spiral order traversal of the array:");
        while (count < n * m) {
            // traverse from top row(left to right)
            for (int col = cmin; col <= cmax && count < n * m; col++) {
                System.out.print(arr[rmin][col] + " ");
                count++;
            }
            rmin++; // move top boundary down

            // traverse from right column(top to bottom)
            for (int row = rmin; row <= rmax && count < n * m; row++) {
                System.out.print(arr[row][cmax] + " ");
                count++;
            }
            cmax--; // move right boundary left

            // traverse from bottom row(right to left)
            for (int col = cmax; col >= cmin && count < n * m; col--) {
                System.out.print(arr[rmax][col] + " ");
                count++;
            }
            rmax--; // move bottom boundary up

            // traverse from left column(bottom to top)
            for (int row = rmax; row >= rmin && count < n * m; row--) {
                System.out.print(arr[row][cmin] + " ");
                count++;
            }
            cmin++; // move left boundary right
        }

        scn.close();
    }
}