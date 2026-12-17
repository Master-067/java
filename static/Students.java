class Students{
    static int count = 0;
    String name ;
    int id ;

    void studentDetails(String name, int id){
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
        Students s1 = new Students();
        s1.studentDetails("hi",1);
        s1.display();

        Students s2 = new Students();
        s2.studentDetails("hi",2);
        s2.display();
    }

}