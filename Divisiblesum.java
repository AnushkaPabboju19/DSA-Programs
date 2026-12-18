public class Divisiblesum {
    
    public static void main(String[]anu){
        int arr[]={1,3,4,2,1,2};
        int sum=0;
        int k=3;
        
        
    
        int prefix[]=new int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            prefix[i]=prefix[i-1]+arr[i];

        }
        int count=0;
        for(int left=0;left<arr.length;left++){
            for(int right=left;right<arr.length;right++){
             
             if(left==0){
                sum=prefix[right];
             }
             else{
                sum=prefix[right]-prefix[left-1];
             }
if(sum%k==0){
    count++;
}


            }
        }
        
        System.out.println(count);
    }
}
    

