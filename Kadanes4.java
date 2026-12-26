public class Kadanes4{
    public static void main(String[]anu){
       int arr[] = {2, -1, 3, -2, 4, -5};
        int currentsum=0,start=0,end=0,tempstart=0;
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            
                 currentsum=currentsum+arr[i];
                 if(currentsum>0){
                 maxsum=Math.max(currentsum,maxsum);
start=tempstart;
end=i;

System.out.println(arr[i]);
            
          
            
            }
            if(currentsum<0){
                currentsum=0;
                tempstart=i+1;
            }
        
      
        }
          System.out.println(maxsum);
        System.out.println(start);
        System.out.println(end);
        for(int i=start;i<end;i++){
            System.out.println(arr[i]);
        }
        

    }
}