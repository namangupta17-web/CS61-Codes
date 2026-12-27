
import java.util.LinkedList;
import java.util.List;

 class class05 {
    // How to make an array
    int[] x = new int[]{1, 2, 3, 4};

}
void main(String[] args) {

    // How to make a list
    List<String> L = new LinkedList<>();
    L.add("a");
    L.add("b");
    System.out.println(L);

    IntList mylist = new IntList(6,null);
    mylist.rest= new IntList(67,null);
    mylist.rest.rest= new IntList(69,null);

    IntList l2=new IntList (6,new IntList(67,new IntList(69,null)));

    IntList l3= new IntList(69,null);
     l3= new IntList(67,l3);
     l3= new IntList(5,l3);
     int x=l2.get(1);




}