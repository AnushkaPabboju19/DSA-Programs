import java.util.HashMap;
class HashMap1{
    public static void main(String[]anu){
        HashMap <Integer,Integer> Anu=new HashMap<>();
        Anu.put(1,5);
        Anu.put(3,9);
        Anu.put(3,10);
        int previous=Anu.get(3);
        Anu.put(3,previous+1); 

        Anu.get(3);
        System.out.println(Anu.get(3));
    
    }
}
