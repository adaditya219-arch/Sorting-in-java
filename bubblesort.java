import java.util.Scanner;
public class bubblesort {
        public static void printArray(int arr[]){
            int n=arr.length;
            for(int i=0;i<n;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
    // Driver method to test above
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the size of the array:");
        int size=sc.nextInt();
         System.out.println("Enter the elements of the array: ");
         int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
     //time complexity of bubble sort is O(n^2)
    //bubble sort method
    for(int i=0; i<arr.length-1;i++){
        for(int j=0;j<arr.length-i-1;j++){
            if(arr[j]>arr[j+1]){ 
                //swap arr[j+1] and arr[j]
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;  
            }
        }
    }
    sc.close();
    printArray(arr);
}
}