import net.sf.saxon.functions.ConstantFunction;

import java.util.ArrayList;
import java.util.List;

public class q2 {
    void main(){
        List<String> lst=new ArrayList<>();
        lst.add("zero");
        lst.add("one");
        lst.set(0,"zed"); //changing the value at index 0 to zed from zero
        System.out.println(lst.get(0));  //lst.get telling me what is at zero
        System.out.println(lst.size());   //tells the length of the list
        if(lst.contains("one")){
            System.out.println("one in last");
        };
        List<Integer> rst= new ArrayList<Integer>();
        rst.add(1);
        rst.add(3);
        rst.add(4);
        rst.add(2);
        List<Integer> rst_2= new ArrayList<Integer>();
        rst_2.add(1);
        rst_2.add(11);
        rst_2.add(4);
        rst_2.add(8);
        List<Integer> rst_3= new ArrayList<Integer>();
        for (Integer elem_1 : rst) {
            for (Integer elem_2 : rst_2) {
                if (elem_1.equals(elem_2)) {
                    rst_3.add(elem_1);
                }
            }
        }







    }
}
