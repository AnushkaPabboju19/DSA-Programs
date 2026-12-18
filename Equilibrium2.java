public class Equilibrium2 {
    public static void main(String[]anu){
        int arr[]={1,7,3,9,5,6};
        int leftsum=0,rightsum=0;
        int prefix[]=new int[arr.length];
         prefix[0]=arr[0];
        for(int i=1;i<arr.length;i++){
           
            prefix[i]=prefix[i-1]+arr[i];


        }
        for(int i=0;i<prefix.length;i++){
        leftsum = (i == 0) ? 0 : prefix[i - 1];
            rightsum=prefix[arr.length-1]-prefix[i];
            if(leftsum==rightsum){
                System.out.println(arr[i]);
            }
        }

    }
}
