package oops;

public class Student {
    //features of student 
    // these variables can be only accessed after creating a object
    int rollno;
    String name;
    String address;
    double marks;
    String semester;

    static String college ="aaaaa";
    //static variables can only be accesed without creating object

    public static void main(String[] args){
        /*classname Student
        student reference variable
        new - reserved keyword ,allocated new memory to object 
        Student() - constructor - used to create object of class*/

        //student 1 have his own properties
        Student student1 = new Student();
        student1.name = "tarzen";
        student1.address = "aaa";
        System.out.print(student1.name);
        System.out.print(student1.address);
        System.out.print(student1.rollno);
        System.out.print(student1.semester);
        System.out.print(student1.marks);

        //student 2 has its own properties
        Student student2 = new Student();
        student2.name = "masha";
        System.out.print(student2.name);
        System.out.print(student2.address);
        System.out.print(student2.rollno);
        System.out.print(student2.semester);
        System.out.print(student2.marks);
        //Both have the same blueprint / template but various properties 

    }
}


// javac oops/Student.java
//java oops.Student