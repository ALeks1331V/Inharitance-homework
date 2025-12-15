class Spis{
    private Elem head;


    public void push(int data){ //Толкает в начало
        Elem tempElement = new Elem(data);
        tempElement.next = head;
            head = tempElement;
    }

    public void pop(){ 
        Elem tempElem = head;
        head = head.next;
        tempElem.print();
    }

    public void print(){
        Elem current = head;
        while(current != null){
            current.print();
            current = current.next;
        }
        System.out.println();
    }
}