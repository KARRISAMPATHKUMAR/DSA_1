import java.util.Scanner;

public class day2_recursion_balanced_parentheses {
     static void generate(int n, int open,int close, String s){
        if(open ==n && close ==n){
            System.out.println(s);
            return;
        }
        if(open < n){
            generate(n,open+1,close,s+"{");
        }
        if(close < open){
            generate(n,open, close+1,s+"}");
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        

            for(int tc=1;tc<=t;tc++){
            
            int n=sc.nextInt();
            System.out.println("Test Case #"+tc+":");
            generate(n, 0, 0, "");
            
        }
        
            /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Main. */
    }
    
}
