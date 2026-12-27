public class IntList{
    //Intlist
    int first;
    IntList rest;
    public IntList(int first,IntList rest){
        this.first=first;
        this.rest=rest;
    }
    /** Return the number of int present in it */
    public int size(){
        if(this.rest==null){
            return 1;
        }
        return this.rest.size()+1;
    }
    /** Return the index given by index i*/
    /** do write examples for recursion and remember
     * we need to think that we are allowed to use the
     * same function but in smaller version
     * in this function it is get(1) returns 10*/
    public int get(int i){
        if(i==0){
            return this.first;
        }
        /**return get(0) returns 67*/
        return this.rest.get(i-1);
    }
    public int getiterative(int i){
        IntList current=this;
        while(i!=0){
            current=current.rest;
            i-=1;
        }
        return current.first;
    }
    //Returns new list by incrementing every element by one
    public IntList incrementrecursivenondestructive(){
        //6->67->69
        //returns 7->68->70
        // incrementrecursivenondestructive gives->68->70
        IntList newRest=null;
        if(rest!=null) {
            newRest = rest.incrementrecursivenondestructive();
        }
        return new IntList(first+1,newRest);
    }
}
