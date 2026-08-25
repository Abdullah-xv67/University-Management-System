import java.util.ArrayList;
public class Department{
private int deptID;
private String deptName;
private ArrayList<Student> students;
private ArrayList<Course> courses;
private ArrayList<Faculty> facultyMembers;

public Department(){
	this(-1,"N/A");
}
public Department(int deptID,String deptName){
	this.deptID=deptID;
	this.deptName=deptName;
	this.facultyMembers=new ArrayList<Faculty>();
        this.courses=new ArrayList<Course>();
        this.students=new ArrayList<Student>();
}
public void setDeptID(int deptID){
	this.deptID=deptID;
}
public int getDeptID(){
	return deptID;
}
public void setDeptName(String deptName){
	this.deptName=deptName;
}
public String getDeptName(){
	return deptName;
}
public void addStudent(Student s){
	students.add(s);
}
public void addFaculty(Faculty f){
	facultyMembers.add(f);
}
public void addCourse(Course c){
	courses.add(c);
}
public String getStudents(){
	String s="";
	for(int i=0;i<this.students.size();i++){
		s+=this.students.get(i);
		s+="\n\n";
	}
return s;

}
public String getCourses(){
	String c="";
	for(int i=0;i<this.courses.size();i++){
	c+=this.courses.get(i);
	c+="\n\n";
	}
return c;
}
public String getFacultyMembers(){
	String f="";
	for(int i=0;i<this.facultyMembers.size();i++){
	f+=this.facultyMembers.get(i);
	f+="\n\n";
	}
return f;
}
@Override
public String toString(){
	return "Department ID: "+deptID+"\nDepartment Name: "+deptName+"\nStudents:\n"+getStudents()+"\nCourses:\n"+getCourses()+"\nFaculty Members:\n"+this.getFacultyMembers();
}
}