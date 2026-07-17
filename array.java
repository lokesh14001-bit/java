// public class arrray {
//     public static void main(String[] args){

//         // int numbers[][] =new int [2][5];

//         // numbers[0][0]=1;
//         // numbers[0][1]=2;
//         // numbers[1][0]=3;
//         // numbers[1][1]=3;
//         //     System.out.println( numbers[0][0]);
//         //     System.out.println( numbers[0][1]);
//         //     System.out.println( numbers[1][0]);
//         //     System.out.println( numbers[1][1]);

//     }
// }

import java.util.Scanner;

public  class array{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter number of rows");
        int rows = sc.nextInt();
          
        System.out.println("enter number of columns");
        int cols = sc.nextInt();
          
        int [][] arr= new int[rows][cols];
    
         System.out.println("enter the array of elements:");
         for (int i=0;i<rows;i++){
            for(int j=0;j<cols;j++)  {
              arr[i][j] =sc.nextInt();
            }
         }






         System.out.println("The 2D array is:");
         for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                
                System.out.print(arr[i][j]+"\t");
            }
            System.out.println(); // Move to the next line after each row
            sc.close(); // Close the scanner to prevent resource leaks5
         }
    }

}