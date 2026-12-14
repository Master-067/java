package oops;
import java.util.Arrays;
public class Students {
    //features of student 
    // these variables can be only accessed after creating a object
    int rollno;
    String name;
    String address;
    double marks;
    String semester;

    static String college ="aaaaa";
    //static variables can only be accesed without creating object
    void takeinput(int rollno,String name,double marks,int semester,String address){
        this.rollno = rollno;
        this.name = name;
        this.marks = marks;
        this.address = address;
        this.semester = semester;
    }
    void show(){
          System.out.println(name); // or this.name  this --> refers to current object
        System.out.println(address);
        System.out.println(rollno);
        System.out.println(semester);
        System.out.println(marks);
        System.out.println("==================================");
    }

    public static void main(String[] args){
        /*classname Student
        student reference variable
        new - reserved keyword ,allocated new memory to object 
        Student() - constructor - used to create object of class*/

        //student 1 have his own properties
        Students student1 = new Students();
        student1.name = "tarzen";
        student1.address = "aaa";
        student1.show();
       
        //student 2 has its own properties
        Students student2 = new Students();
        student2.name = "masha";
        student2.show();
        
    }
}


// javac oops/Student.java
//java oops.Student
