 import java.util.*;

 public class arraysort{
    public static void main (String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the numbers of rows: ");
        int rows=sc.nextInt();
        System.out.print("Enter the numbers of cols: ");
        int cols=sc.nextInt();
        System.out.print("The element of raw and cols: ");
        int[][] numbers = new int[rows][cols];

        for(int i=0;i<rows;i++){
            for(int j= 0;j<cols;j++){
                numbers[i][j]=sc.nextInt();
            }
        }
        //System.out.print("Enter the value of x: ");
        // int x =sc.nextInt();
         
         for(int j=0;j<cols;j++){
            for(int i= 0;i<rows;i++){
        // if (numbers[i][j]==x) {
           // System.out.println("x found at location ( " + i +","+ j +")" );
         
         
         
        // System.out.println("The 2d array is:- ");
         //for(int i=0;i<rows;i++){
           // for(int j=0;j<cols;j++){
                System.out.print(numbers[i][j] +" " );
            }
            System.out.println();
            
        }
            sc.close();
    }
}