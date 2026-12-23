import java.util.Scanner;

class selectionsort {
     public static void printarray(int array[]){
           int n=array.length;
           for(int i=0;i<n;i++){
                System.out.print(array[i]+" ");
           }
           System.out.println();
     }
     // Driver method to test above
     public static void main (String args[]){
          Scanner sc = new Scanner(System.in);
          System.out.print("Enter the size of the array:");
          int size=sc.nextInt();
            System.out.print("Enter the elements of the array: ");
            int array[]= new int[size];
            for(int i=0;i<size;i++){
                array[i]=sc.nextInt();
            }
            //time complexity of selection sort is O(n^2)
            //selection sort method
         for(int i=0;i<size-1;i++){
           int smallest=i;
            for(int j=i+1;j<size;j++){
                if(array[j]>array[smallest]){
                   smallest=j;
                }
            }
            //swap the found minimum element with the first element
            int temp=array[smallest];
            array[smallest]=array[i];
            array[i]=temp;
         }
         System.out.print("Sorted array: ");
         printarray(array);
        sc.close();
     }
}
