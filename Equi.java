public class Equi {
    public static void main(String[] args) {

        int arr[] = {2,4,3,5,1};

        int prefix[] = new int[arr.length];

        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
        for(int i=0;i<prefix.length;i++){
            int rs=0,ls=0;
            if(i>0){ 
            ls=prefix[i-1];
            }
            rs=prefix[prefix.length-1]-prefix[i];
        
        
        if(ls==rs){
            System.out.println( i +"is the index");
        }
        }
}}
