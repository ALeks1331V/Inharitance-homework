public class Elem{
    public int inf;
    public Elem next;

    public Elem(int data){
        this.inf = data;
        this.next = null;
    }
    public void print(){
        System.out.println(inf);
    }

    public int getInfo(){
        return inf;
    }
}