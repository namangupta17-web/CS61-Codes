import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class q3 {
    List<String> build_less_than_map(Map<Integer,Integer> K){
        Map<Integer,Integer> ki=new HashMap<>();
        for(Integer b: K.keySet()){
            for(Integer l: K.keySet()){
                if(b>l){
                    ki.put(b,l);
                }
            }
        }

        System.out.println("x");
        return List.of();
    };
    void main(){
        Map<Integer,Integer> tes=new HashMap<>();
        tes.put(1,1);
        tes.put(2,3);
        tes.put(3,2);
        List<String> hy=build_less_than_map(tes);

    }

};
