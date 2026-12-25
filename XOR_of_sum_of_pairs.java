import java.util.Scanner;
import java.util.*;
public class XOR_of_sum_of_pairs { 
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int arr[]=new int[n];
            int a=0;
            for(int i=0;i<n;i++){
                int val =sc.nextInt();
                
                a=a^(val<<1);

            }
            System.out.println(a);
            
            


        }
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Main. */
    }


    
}
