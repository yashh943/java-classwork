public class Student {
    int Roll_no;
    String Name;
    String Department;
    float Age;
    static String collegeName="KIET;

    public void studying(int no_of_hours){
        System.out.println("student" + Name+ "is studying for "+no_of_hours );
    }
    public void readAndwrite(){
        System.out.println("The student can read and write");
    }
    public void display(){
        System.out.println("Student name is" + Name + ",age is" + Age);
    }
    public void payfee(){
        System.out.println();
    }

    public static void main(String[] args) {
        Student student1=new Student();
        Student student2=new Student();
        student1.display();
        student1.readAndwrite();
        student1.Name="yash";
        student1.Roll_no=10;
        student1.Department="ai";
        student1.Age=20;
        student1.display();



    }

}
