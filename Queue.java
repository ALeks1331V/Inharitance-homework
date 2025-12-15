class Queue extends Spis{

    private Elem head;
    
    @Override //Толкает элемент в конец
    public void push(int data){
        Elem tempElement = new Elem(data);
        if (head == null){ 
            tempElement.next = head;
            head = tempElement;
        }
        else{
            Elem current = head;
            while(current.next != null){
                current = current.next;
            }
            tempElement.next = current.next;
            current.next = tempElement;
        }
    }

    //pop() - берет из начала
}