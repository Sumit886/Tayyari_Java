package recursion;
import java.util.*;

public class printsubstrings {
    public static void subsets(String ans,String s,int idx,List<String> List){
        if(idx==s.length()){
            if(ans.length()!=0) {//ans.length means total letters kitne h yadi 0 hua then toh add nhi krengey
                List.add(ans);                 //isme hmne arraylist m add kiya h hm simply print bhi kr skte the
            }
            return;

        }
        char ch=s.charAt(idx);
        subsets(ans+ch,s,idx+1,List);//pick
        subsets(ans,s,idx+1,List);//skip

    }

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String s="abc";
        List<String> List=new ArrayList<>();
        subsets("",s,0,List);
        Collections.sort(List);//lexographically matlab pehle a ab abc .....................
        System.out.print(List+" ");



    }
}
