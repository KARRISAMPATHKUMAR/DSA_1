import java.util.Scanner;

public class day2_subset_sum {
     static boolean funsub(int arr[],int n,int k,int idx,int sum){
            if(idx==n){
                
                if(sum==k){
                    return true;
                }
                return false;

                
            }
            boolean include =funsub(arr,n,k,idx+1,sum+arr[idx]);
            boolean exclude=funsub(arr,n,k,idx+1,sum);
            return (include || exclude);


        }
        public static void main(String[] args){ 
       Scanner sc=new Scanner(System.in);
       int t=sc.nextInt();
       while(t-->0){
        int n=sc.nextInt();
        int k=sc.nextInt();
        int arr[]=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        if(funsub(arr,n,k,0,0)==true){
            System.out.println("YES");

        }
        else{
            System.out.println("NO");
        }


       }
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Main. */
    }
    
}
