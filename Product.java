import java.util.*;
public class Product {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a digit");
        int n=sc.nextInt();
        int product=1;
      while(n>0){
        int Digit=n%10;
       product=product*Digit;
        n=n/10;

        }
        System.out.println(product);



    }
}
