package come;

public class student {
//	protected String Name;
//	protected String Department;
    ////	final  String Department = "AI";
//	int Roll_No;
//	public int Age;
//	static String CollegeName = "KIET";

    String Name;
    String Department;
    //	final  String Department = "AI";
    int Roll_No;
    int Age;
    static String CollegeName = "KIET";
    //Constructor
    public student(String Name, String D, int Roll_No, int Age) {
        this.Name = Name;
        this.Department = D;
        this.Roll_No = Roll_No;
        this.Age = Age;

    }

    //Default Constructor
    public student() {
        this.Name = null;
        this.Department = null;
        this.Roll_No = 0;
        this.Age = 0;

    }

    //Copy Constructor
    public student(student  Student) {
        this.Name  =  Student.Name;

    }

    public void studying(int numberOfHours) {
        System.out.println("The student" +  Name + " is studying for" + numberOfHours);
    }
    public void readAndwrite() {
        System.out.println("The student can read and write");
    }
    public void displayInfo() {
        System.out.println("The student name is " + Name + " and age is " + Age + ", roll no is " + Roll_No + ", department is " + Department);
    }
    public void payfee() {
        System.out.println("The student " + Name + " paid the tution fee");
    }
    public void Search(int Roll_No){
        System.out.println("searching by"+Roll_No);
    }
    public void Search(String Name,String Department){
        System.out.println(Name+Department);
    }
    public void Search(int roll_No,String Name){
        System.out.println(roll_No+Name);
    }
    public void Search(String Name,int roll_No){
        System.out.println(Name+roll_No);
    }
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        student std1 = new student(); // by default constructor
        student std2 = new student("Rohan","AI",1,19);
//		std1.studying(5);
        std1.displayInfo();
        std2.displayInfo();
//		std1.Name = "Yash";
//		std1.Roll_No = 1;
//		std1.Age = 18;
//		std1.Department = "CSEAI";
//		std1.displayInfo();

//		System.out.println("College name is " + Student.CollegeName);
//		System.out.println("College name is " + std1.CollegeName);
//		Student.CollegeName = "ABES";
//		System.out.println("College name is " + std2.CollegeName);
//		std1.CollegeName = "IIT";
//		System.out.println("College name is " + std1.CollegeName);
//		System.out.println("College name is " + std2.CollegeName);

//		std1.Department = "AIML"; //error(final department)
    }
}
