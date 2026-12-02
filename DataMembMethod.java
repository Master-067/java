class hell{
    int a = 10;
    private void display(){
        System.out.println(a);
    }
}


class DataMembMethod {

    // Three data members
    private int rollno = 101;
    String name = "Arun";           // Default
    public double mark = 95.5;

    // Three methods

    // Private method
    private void displayRollno() {
        System.out.println("Roll Number: " + rollno);
    }

    // Default method
    void displayName() {
        System.out.println("Name: " + name);
    }

    // Public method
    public void displayMark() {
        System.out.println("Mark: " + mark);
    }

    // Public method to access private method
    public void displayAll() {
        displayRollno();
        displayName();
        displayMark();
    }

    public static void main(String[] args) {

        DataMembMethod s = new DataMembMethod();
        s.displayRollno();
        s.displayAll();

        hell d = new hell();
        d.display();
    }
}
