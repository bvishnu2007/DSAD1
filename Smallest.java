public class Smallest {
   
    public static void main(String[] args) {
        int[] arr={10,20,30,40,50};
         int Smallest=arr[0];
        for(int i=0;i<=arr.length-1;i++)
        {
            if(arr[i]<Smallest){
                Smallest=arr[i];
            }
        }
        System.out.println("Smallest :"+Smallest);
    }
}
