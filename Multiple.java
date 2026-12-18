public class Multiple {
    
    public static void main(String[]anu){
        int arr[]={1,2,3,5,-1,2,1};
        int k=3;
        int prefix[]=new int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            prefix[i]=prefix[i-1]+arr[i];

        }
      int sum=0,count=0;
      for(int i=0;i<prefix.length-1;i++){
        for(int j=i;j<prefix.length;j++){

        
        if (i==0){
            sum=prefix[j];
        }
        else{
            sum=prefix[j]-prefix[i-1];
        }
        if(sum%k==0){
            count++;
            
        }
        
    }
    }
    if(count>=2){

System.out.println(true);
    }
else 
    {
    System.out.println(false);
}
      


    }
}
    

