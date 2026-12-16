class StaticMembers{
    static int i;
    int j;
    void display(){
        i+=1;
        j+=1;
        System.out.println(i+"    "+j);
    }
    public static void main(String[] args){
        StaticMembers o1 = new StaticMembers();
        StaticMembers o2 = new StaticMembers();
        o1.display();
        o2.display();
    }
}
