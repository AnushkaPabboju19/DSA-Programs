public class Positivekad {
    public static void main(String []anu){
        int arr[]= {-5,-2,-8,-1};
        int maxsum=arr[0];
        int currentsum=0;
        for(int i=0;i<arr.length;i++){
            currentsum=Math.max(currentsum+arr[i],arr[i]);
    
    maxsum=Math.max(maxsum,currentsum);

}
System.out.println(maxsum);
    }
}
