public class Msum {
     
    public static void main (String[]anu){
        int arr[] = {2,4,3,5,1};
       int sum=0;
        int maxsum=0;

        int prefix[] = new int[arr.length];

        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
        for(int i=0;i<prefix.length-2;i++){
            for(int j=i;j<prefix.length;j++){
                if(i==0){
                    sum=prefix[i+2];

                }
                else{
                    sum=prefix[i+2]-prefix[i-1];

                }
                if(sum>maxsum){
                    maxsum=sum;
                }
            }
        }
        System.out.println(maxsum);
    }
}