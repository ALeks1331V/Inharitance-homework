class Deck extends Spis{
    private Elem head;

    //Наследуем push в на чало от Spis

    public void pushEnd(Elem tempElement){ 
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

        public int popEnd(){ //Вывод и удаление последнего элемента
        Elem current = head;
        Elem temp = null;
        while(current.next != null){
            temp = current;
            current = current.next;
        }  
        int info = current.getInfo();
        temp.next = null;
        current = null;
        return info;
    }

}