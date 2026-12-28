import java.util.Arrays;
import java.util.Scanner;

public class day2_recursion_subsetsofanarray {
    
     static void subfun (int arr[],int n,int idx,String curr){
        for(int i=idx;i<n;i++){
            String next=curr+arr[i]+" ";
            System.out.println(next);
            subfun(arr,n,i+1,next);
        }


    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int arr[]=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            Arrays.sort(arr);
            
            subfun(arr,n,0,"");
            System.out.println();



        }
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Main. */
    }
}
