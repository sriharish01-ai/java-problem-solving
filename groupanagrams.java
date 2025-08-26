import java.util.*;
public class groupanagrams{
    public static List<List<String>> anagramm(String[] s){
        HashMap<String,ArrayList<String>> pr=new HashMap<>();
        for(String word:s){
            char[] ch=word.toCharArray();
            Arrays.sort(ch);
            String sortedword=new String(ch);
            if(!pr.containsKey(sortedword)){
                pr.put(sortedword,new ArrayList<>());
            }
            pr.get(sortedword).add(word);
        }
        return new ArrayList<>(pr.values());

    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        String[] s=new String[n];
        for(int i=0;i<n;i++) {
            s[i] = sc.nextLine();
        }
        List<List<String>> p= anagramm(s);
        for(List<String> map:p) {
            System.out.print(map);
        }
}
}