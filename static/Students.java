class Students{
    static int count = 0;
    String name ;
    int id ;

    Students(String name, int id){
        this.name = name;
        this.id = id;
        count++;
    }

    void display(){
        System.out.println("NAME :"+name);
        System.out.println("id : "+id);
        System.out.println("TOTAL COUNT : "+ count+"\n\n" );
    }

    public static void main(String[] args){
        Students s1 = new Students("hi",1);
        s1.display();

        Students s2 = new Students("hello",2);
        s2.display();
    }

}