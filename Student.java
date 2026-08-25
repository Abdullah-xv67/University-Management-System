import java.util.ArrayList;
public class Student extends Person{
private double cgpa;
private ArrayList<Enrollment> enrolledCourses;
private int academicYear;

public Student(){
	this(-1,"N/A","N/A",-1,-1);
}
public Student(int id,String name,String email,double cgpa,int academicYear){
	super(id,name,email);
	this.academicYear=academicYear;
	this.cgpa=cgpa;
	this.enrolledCourses = new ArrayList<Enrollment>();
}
public void setAcademicYear(int academicYear){
	this.academicYear=academicYear;
}
public int getAcademicYear(){
	return academicYear;
}
public void setCGPA(double cgpa){
	this.cgpa=cgpa;
}
public double getCGPA(){
	return cgpa;
}
@Override
public void  setID(int id){
	this.id=id;
}
@Override
public int getID(){
	return id;
}
@Override
public void setName(String name){
	this.name=name;
}
@Override
public String getName(){
	return name;
}
@Override
public void setEmail(String email){
	this.email=email;
}
@Override
public String getEmail(){
	return email;
}
public void enrollCourse(Course c,String semester){
        Enrollment e =new Enrollment(this,c,semester);
        enrolledCourses.add(e);
        c.addStudent(this);
    }
public ArrayList<Enrollment> getEnrolledCourses(){
	return enrolledCourses;
}
@Override
public String toString(){
		return super.toString()+"\nCGPA: "+cgpa+"\nAcademic Year: "+academicYear+"\nEnrolled Courses: "+getEnrolledCourses();
	}
}