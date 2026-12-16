
class Person {
    String name;
    void display(){
        System.out.println(name);
    }
}
public class Student extends Person{
    public static void main(String[] args){
        Student s1 = new Student();
        s1.display();
    }
}
