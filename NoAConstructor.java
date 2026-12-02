class NoAConstructor{
    int a ;
    byte b;
    short s;
    long l;
    double d;
    float f;
    boolean bo;
    char c;
    String str;
    
    public void print(){
        System.out.println(a);
        System.out.println(b);
        System.out.println(l);
        System.out.println(d);
        System.out.println(f);
        System.out.println(bo);
        System.out.println(c);
        System.out.println(str);
    }

    public static void main(String[] args){
        NoAConstructor c = new NoAConstructor();
        c.print();

    }
}