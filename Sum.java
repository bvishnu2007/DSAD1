import java.util.*;
public class Sum {
 
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter anumber");
        int n=sc.nextInt();
        int[] arr=new int[n];
        int sum=0;
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
          sum=sum+arr[i];
        }
        System.out.println(sum);
    }
}
