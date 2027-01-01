import java.util.HashMap;
import java.util.Map;

public class map {
    void main(){
        Map<String,String > map=new HashMap();
        map.put("hello","hi");
        map.put("hello","goodbye");
        System.out.println(map.get("hello"));
        System.out.println(map.size());
        if(map.containsKey("hello")){
            System.out.println("\t hello \t in map");
        }
        for(String key: map.keySet()){
            System.out.println(key);
        }
    }
}
