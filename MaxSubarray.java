public class MaxSubarray {
    public static void main(String []anu){
        int arr[] = {2, -1, 3, -4, 5, 2};
        int prefix[]=new int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            prefix[i]=arr[i]+prefix[i-1];

        }
        int max=prefix[0];
        int sum=0;
        for(int left=0;left<arr.length;left++){
            for(int right=left;right<arr.length;right++){
                if(left==0){
                    sum=prefix[right];
                }
                else{
                    sum=prefix[right]-prefix[left-1];
                }
if(sum>max){
            max=sum;
        }
            }
        }
        
        System.out.println(max);

    }
    
}
