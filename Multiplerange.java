public class Multiplerange {
    public static void main(String[]anu){
        int arr[]={2,4,1,3,5};
        int prefix[]=new int[arr.length];
       
        int range1=0;
        int range2=0;
        int range3=0;
         prefix[0]=arr[0];
        
       
        for(int i=1;i<arr.length;i++){
            prefix[i]=arr[i]+prefix[i-1];
            range1=prefix[2];
            range2=prefix[4]-prefix[0];
            range3=prefix[3]-prefix[1];
            


        }
        System.out.println(range1);
         System.out.println(range2);
          System.out.println(range3);
    }
}
