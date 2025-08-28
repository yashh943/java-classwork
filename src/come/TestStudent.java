package come;

public class TestStudent {
    public static void main(String[] args) {


            // TODO Auto-generated method stub
            student S1 = new student("Rohan", "CSEAI", 67, 20);
            System.out.println("The namme of the student is " + S1.Name);
            RegularStudent rs = new RegularStudent("Riya", "AI", 90, 19, 90, "H703");
            hostelStudent hs=new hostelStudent("riya","cse",67,19,67,"h909","cv",78);
            rs.displayInfo();
            rs.payfee();
            s1.payfee();
            hs.payfee();
        }
}
