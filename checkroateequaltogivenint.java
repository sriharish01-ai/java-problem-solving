import java.util.*;
public class checkroateequaltogivenint {
    public static boolean result(int[] arr1,int[]arr2){
        int n=arr1.length;

        if(n!=arr2.length){
            return false;
        }
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int val:arr1){
            map.put(val,map.getOrDefault(val,0)+1);

        }
        for(int val:arr2){
            if(!map.containsKey(val))
                return false;

            map.put(val,map.get(val)-1);
            if(map.get(val)<0)
                return false;

        }

        StringBuilder s1=new StringBuilder();
        StringBuilder s2=new StringBuilder();
        for(int i=0;i<n;i++){
            s1.append(arr1[i]).append(",");
            s1.append(arr2[i]).append(",");

        }
        String s=s1.toString()+s1.toString();
        return s.contains(s2.toString());



    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr1 = new int[n];
        for(int i=0;i<n;i++){
            arr1[i]=sc.nextInt();
        }
        int p=sc.nextInt();
        int[] arr2 = new int[p];

        for(int j=0;j<p;j++){
            arr2[j]=sc.nextInt();
        }
       if(result(arr1,arr2)){
           System.out.print("matched");
       }
       else{
           System.out.print("not matches");
       }

    }
}
