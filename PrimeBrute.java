import java.util.*;

public class PrimeBrute {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("eenter a number");
        int n=sc.nextInt();
       int count=0;
       if(n<=1)
       {
        System.out.println("not prime");
       }else{
        for(int i=2;i<n;i++)
        {
            if (n%i==0) {
                
            
            count++;
            break;
            }
        }
        if(count==0)
        {
            System.out.println("prime");

        }else{
            System.out.println("not prime");
        }

       }





    }
}
