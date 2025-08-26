import java.util.*;
public class movezerostoleft{
    public static void movezerotoleftt(int[] arr){
        int left=arr.length-1;
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]!=0){
                arr[left]=arr[i];
                left--;
            }
        }
        while(left>=0){
            arr[left]=0;
            left--;
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        movezerotoleftt(arr);
        for(int num:arr){
            System.out.print( num);
        }
    }
}

