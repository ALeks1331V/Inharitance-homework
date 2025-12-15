class main{
    public static void main(String[] args){
        Spis spisok = new Spis();
        spisok.push(4);
        spisok.push(7);
        spisok.push(9);
        spisok.push(2);
        System.out.println("Наш список: ");
        spisok.print();
        System.err.println("Pop element:\n");
        spisok.pop();


    }
}