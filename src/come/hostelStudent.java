package come;

public class hostelStudent extends RegularStudent{
    String hostel_name;
    int room_no;


    public hostelStudent(String Name, String D, int Roll_No, int Age, int attendance_per, String class_room,String hostel_name,int room_no) {
        super(Name, D, Roll_No, Age, attendance_per, class_room);
        this.hostel_name="CV Raman";
        this.room_no=415;
    }
}
