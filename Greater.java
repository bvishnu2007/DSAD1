public class Greater {
   
    public static void main(String[] args) {
        int[] arr={10,20,30,40,50};
         int count=0;
        for(int i=0;i<=arr.length-1;i++)
        {
            if(arr[i]>20){
                count++;
            }
        }
        System.out.println(count);
    }
}
