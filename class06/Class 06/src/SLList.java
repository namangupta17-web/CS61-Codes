//AN SLList is a list of integers ,which hides the terrible truth of the nakedness within

public class SLList {
    //NOTE:pls dont play with firsttt

    public IntNode first;
    public SLList(int x){
        first= new IntNode(x,null);
    }
    //add x in the front
    public void Addfirst(int x) {
        first=new IntNode(x,first);
    }
    //returns the first item of the list
    public int GetFirst(){
        return this.first.item;
    }
    public void AddLast(int x){
        IntNode K=first;
        while(K.next!=null){
            K=K.next;
        }
        K.next=new IntNode(x,null);
    }
    public static void main(String[] args) {
        //Creating a SLList with the item 10
        SLList L=new SLList(10);
        L.Addfirst(5);
        L.Addfirst(15);
        L.Addfirst(25);
        L.AddLast(67);
        System.out.println("heyyyy");


    }
}
