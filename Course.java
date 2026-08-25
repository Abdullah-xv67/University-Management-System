import java.util.ArrayList;
public class Course{
private String courseCode;
private String courseTitle;
private int creditHours;
private int courseCapacity;
private Schedule schedule;
private Faculty courseInstructor;
private ArrayList<Student> enrolledStudents;

public Course(){
	this("N/A","N/A",-1,-1);
}
public Course(String courseCode,String courseTitle,int creditHours,int courseCapacity){
	this.courseCode=courseCode;
	this.courseTitle=courseTitle;
	this.creditHours=creditHours;
	this.courseCapacity=courseCapacity;
	this.enrolledStudents=new ArrayList<Student>();
        this.schedule=new Schedule();
}
public void setCourseCode(String courseCode){
	this.courseCode=courseCode;
}
public String getCourseCode(){
	return courseCode;
} 
public void setCourseTitle(String courseTitle){
	this.courseTitle=courseTitle;
}
public String getCourseTitle(){
	return courseTitle;
} 
public void setCreditHours(int creditHours){
	this.creditHours=creditHours;
}
public int getCreditHours(){
	return creditHours;
}
public void setCourseCapacity(int courseCapacity){
       this.courseCapacity=courseCapacity;
}
public int getCourseCapacity(){
        return courseCapacity;
}
public void setSchedule(Schedule s){
        this.schedule=s;
}
public Schedule getSchedule(){
        return schedule;
}
public void setCourseInstructor(Faculty f){
        this.courseInstructor=f;
}
public Faculty getCourseInstructor(){
        return courseInstructor;
}
public String getEnrolledStudents(){
        String s="";
	for(int i=0;i<this.enrolledStudents.size();i++){
		s+=this.enrolledStudents.get(i);
		s+="\n\n";
	}
return s;
}
public void addStudent(Student st){
        if(enrolledStudents.size()<courseCapacity){
            enrolledStudents.add(st);
        }
	else{
            System.out.println("Student cannot be enrolled course is at maximum capacity!");
        }
}
@Override
public String toString(){
        return "Course Code: "+courseCode+"\nCourse Title: "+courseTitle+"\nCredit Hours: "+creditHours+"\nCourse Capacity: "+courseCapacity;
}
}