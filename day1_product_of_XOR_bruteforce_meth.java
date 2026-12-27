import java.util.Scanner;

public class day1_product_of_XOR_bruteforce_meth {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int arr[]=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();

            }
            int pro=1;
            for(int i=0;i<n;i++){
                for(int j=i+1;j<n;j++){
                    int xx=arr[i]^arr[j];
                     pro=(pro*xx);
                  
                }
            }
            System.out.println(pro);            
        }
    
}
}
