import java.util.ArrayList;
import java.util.List;

public class q3 {
    void main(){
    List<String> lst= new ArrayList<>();
    lst.add("new");
    lst.add("okok");
    lst.add("heyy");
    lst.add("cat");
    for(int i=0;i<lst.size();i++){
       String elem=lst.get(i).toUpperCase();
       lst.set(i,elem);
    }
}}
