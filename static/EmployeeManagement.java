class Employee{
    int empid ;
    String name;
    int salary;
    static int id = 1001;
    static int count = 0;

    Employee(String name,int salary){
        this.name = name;
        this.salary = salary;
        empid = id;
        id++;
        count++;
    }

    void display(){
        System.out.println("Employee id : "+empid);
        System.out.println("Employee name : "+name);
        System.out.println("Employee salary : "+salary+"\n\n");
    }

    static void totalemployee(){
        System.out.println("total no .of employees : "+count);
    }

}
class EmployeeManagement{
    public static void main(String[] args){
        Employee e1 = new Employee("hi",10000);
        Employee e2 = new Employee("hello",20000);

        e1.display();
        e2.display();

        Employee.totalemployee();
    }
}